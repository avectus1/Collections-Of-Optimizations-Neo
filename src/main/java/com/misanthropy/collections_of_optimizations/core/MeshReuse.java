package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.logging.LogUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.fml.ModList;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

/**
 * Mesh reuse: records what an entity or block entity renderer writes into the level's buffer source (every vertex
 * call, in order, with the buffer it went to) and, on the next few frames, writes the same calls again moved by how
 * the pose changed instead of running the renderer.
 *
 * <p>Unlike Collections of Optimizations for Forge, which tried every renderer and backed out of the ones it caught
 * misbehaving, this only takes renderers known to be plain: vanilla entity types drawn by vanilla living-entity
 * renderers with only vanilla layers, and vanilla block entities drawn by vanilla renderers (plus ids the player
 * lists). Modded renderers, the ones that keep state between frames (dragon tails, chains, physics), never run
 * through it unless listed. On top of that:
 * <ul>
 *   <li>a block entity is only replayed after two recordings in a row came out the same, so anything animating
 *   (a chest opening, a banner in the wind, a spinning item) keeps rendering every frame;</li>
 *   <li>an entity is replayed for at most {@code 1/hz} of a second, and never while hurt, dying, leashed, riding,
 *   ridden, glowing, being the camera, or while hitboxes are shown;</li>
 *   <li>anything a renderer does outside the buffer source (drawing directly, flushing a batch itself, writing to a
 *   consumer that is not a plain buffer, throwing) cancels the recording and turns reuse off for that type;</li>
 *   <li>nothing is reused while an Iris shader pack is on, and with Entity Model Features installed entities are left
 *   alone (its animations can keep state per frame); block entities still go through the same-twice check.</li>
 * </ul>
 */
public final class MeshReuse {
    private static final Logger LOGGER = LogUtils.getLogger();

    public interface Holder {
        Cache coo$meshCache(boolean create);
    }

    private static final boolean EMF = ModList.get() != null && ModList.get().isLoaded("entity_model_features");
    private static final boolean SODIUM = ModList.get() != null && ModList.get().isLoaded("sodium");

    private static int frame;
    /** Test hooks: an extra buffer source treated like the level's, and a fixed reuse interval (0 = normal). */
    public static MultiBufferSource testSource;
    public static int forceInterval;
    public static long replays;
    public static long records;
    private static long lastFrameNanos;
    private static double frameNanos = 1.0E9 / 60.0;
    private static int entityInterval = 1;
    private static int blockEntityInterval = 1;
    private static boolean shaders;
    private static Cache recording;
    private static int flushDepth;
    private static final Recorder RECORDER = new Recorder();

    private static final Map<Object, Boolean> RENDERER_OK = new IdentityHashMap<>();
    private static final Set<Object> UNSAFE_TYPES = java.util.Collections.newSetFromMap(new IdentityHashMap<>());
    private static String allowSource;
    private static Set<ResourceLocation> allow = Set.of();

    private static final java.nio.ByteBuffer EMPTY = java.nio.ByteBuffer.allocateDirect(0);
    private static java.nio.ByteBuffer SCRATCH = java.nio.ByteBuffer.allocateDirect(64 * 1024);
    private static final Matrix4f DELTA = new Matrix4f();
    private static final Matrix3f DELTA_NORMAL = new Matrix3f();

    private MeshReuse() {
    }

    // ---------------------------------------------------------------- frame state

    public static void beginFrame() {
        long now = System.nanoTime();
        if (lastFrameNanos != 0L) {
            long spent = now - lastFrameNanos;
            if (spent > 0L && spent < 250_000_000L) {
                frameNanos += (spent - frameNanos) * 0.05;
            }
        }
        lastFrameNanos = now;
        frame++;
        if ((frame & 255) == 1) {
            shaders = IrisCheck.shaderPackInUse();
        }
        int hz = CoOConfig.vanillaMeshReuseHz;
        if (hz <= 0) {
            hz = Math.max(Minecraft.getInstance().getWindow().getRefreshRate(), 60);
        }
        entityInterval = forceInterval > 0 ? forceInterval : interval(hz);
        blockEntityInterval = forceInterval > 0 ? forceInterval : interval(Math.max(1, CoOConfig.vanillaBlockEntityMeshReuseHz));
        recording = null;
        flushDepth = 0;
    }

    private static int interval(int hz) {
        int k = (int) (1.0E9 / hz / frameNanos);
        return Math.max(1, Math.min(k, 8));
    }

    /** Called when resource packs reload: renderer instances change. */
    public static void reset() {
        RENDERER_OK.clear();
        UNSAFE_TYPES.clear();
    }

    private static boolean levelSource(MultiBufferSource buffers) {
        return buffers == Minecraft.getInstance().renderBuffers().bufferSource() || buffers == testSource && buffers != null;
    }

    private static Set<ResourceLocation> allowList() {
        String raw = CoOConfig.vanillaMeshReuseAllow;
        if (raw != allowSource) {
            Set<ResourceLocation> ids = new HashSet<>();
            for (String part : raw.split(",")) {
                ResourceLocation id = ResourceLocation.tryParse(part.trim());
                if (id != null && !part.isBlank()) {
                    ids.add(id);
                }
            }
            allow = ids;
            allowSource = raw;
            RENDERER_OK.clear();
        }
        return allow;
    }

    private static boolean vanillaClass(Object o) {
        return o.getClass().getName().startsWith("net.minecraft.");
    }

    // ---------------------------------------------------------------- entities

    @FunctionalInterface
    public interface Draw {
        void draw(MultiBufferSource buffers);
    }

    public static void renderEntity(EntityRenderer<?> renderer, Entity entity, PoseStack poseStack, MultiBufferSource buffers, int light, Draw original) {
        int k = entityInterval;
        if (!CoOConfig.vanillaReuseEntityMeshes || k <= 1 || shaders || recording != null || !levelSource(buffers)
                || !entityEligible(renderer, entity)) {
            original.draw(buffers);
            return;
        }
        Cache cache = ((Holder) entity).coo$meshCache(true);
        int key = light;
        if (cache.usable(frame, k, entity.getId() * 7, buffers, key)) {
            cache.replay(poseStack, buffers);
            replays++;
            return;
        }
        if (!record(cache, poseStack, buffers, key, false, original) && UNSAFE_TYPES.add(entity.getType())) {
            LOGGER.info("Mesh reuse off for {}: its renderer does more than write vertices", BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()));
        }
    }

    private static boolean entityEligible(EntityRenderer<?> renderer, Entity entity) {
        if (entity instanceof Player || UNSAFE_TYPES.contains(entity.getType())) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (entity == mc.getCameraEntity() || mc.getEntityRenderDispatcher().shouldRenderHitBoxes()
                || entity.isVehicle() || entity.isPassenger() || entity.isCurrentlyGlowing()) {
            return false;
        }
        if (entity instanceof LivingEntity living && (living.hurtTime > 0 || living.deathTime > 0 || living.isDeadOrDying())) {
            return false;
        }
        if (entity instanceof Mob mob && mob.isLeashed()) {
            return false;
        }
        Set<ResourceLocation> allowed = allowList();
        Boolean ok = RENDERER_OK.get(renderer);
        if (ok == null) {
            ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
            if (allowed.contains(id)) {
                ok = true;
            } else {
                ok = !EMF && "minecraft".equals(id.getNamespace()) && renderer instanceof LivingEntityRenderer<?, ?> living
                        && vanillaClass(renderer) && vanillaClass(living.getModel()) && vanillaLayers(living);
            }
            RENDERER_OK.put(renderer, ok);
        }
        return ok;
    }

    private static boolean vanillaLayers(LivingEntityRenderer<?, ?> renderer) {
        List<? extends RenderLayer<?, ?>> layers = ((LivingRendererLayers) renderer).coo$layers();
        for (RenderLayer<?, ?> layer : layers) {
            if (!vanillaClass(layer)) {
                return false;
            }
        }
        return true;
    }

    /** Access to LivingEntityRenderer#layers (see MixinLivingEntityRendererLayers). */
    public interface LivingRendererLayers {
        List<? extends RenderLayer<?, ?>> coo$layers();
    }

    // ---------------------------------------------------------------- block entities

    public static void renderBlockEntity(BlockEntityRenderer<?> renderer, BlockEntity blockEntity, PoseStack poseStack,
                                         MultiBufferSource buffers, int light, int overlay, Draw original) {
        int k = blockEntityInterval;
        if (!CoOConfig.vanillaReuseBlockEntityMeshes || k <= 1 || shaders || recording != null || !levelSource(buffers)
                || blockEntity.isRemoved() || blockEntity.getLevel() != Minecraft.getInstance().level
                || !blockEntityEligible(renderer, blockEntity)) {
            original.draw(buffers);
            return;
        }
        Cache cache = ((Holder) blockEntity).coo$meshCache(true);
        int key = light ^ overlay * 31;
        if (cache.usable(frame, k, Long.hashCode(blockEntity.getBlockPos().asLong()) * 7, buffers, key)) {
            if (cache.still) {
                cache.replay(poseStack, buffers);
                replays++;
            } else {
                original.draw(buffers);
            }
            return;
        }
        if (!record(cache, poseStack, buffers, key, true, original) && UNSAFE_TYPES.add(blockEntity.getType())) {
            LOGGER.info("Mesh reuse off for {}: its renderer does more than write vertices",
                    BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntity.getType()));
        }
    }

    private static boolean blockEntityEligible(BlockEntityRenderer<?> renderer, BlockEntity blockEntity) {
        if (UNSAFE_TYPES.contains(blockEntity.getType())) {
            return false;
        }
        Set<ResourceLocation> allowed = allowList();
        Boolean ok = RENDERER_OK.get(renderer);
        if (ok == null) {
            ResourceLocation id = BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntity.getType());
            ok = id != null && (allowed.contains(id) || "minecraft".equals(id.getNamespace()) && vanillaClass(renderer));
            RENDERER_OK.put(renderer, ok);
        }
        return ok;
    }

    // ---------------------------------------------------------------- recording

    /** @return false when the renderer did something that can't be replayed */
    private static boolean record(Cache cache, PoseStack poseStack, MultiBufferSource buffers, int key, boolean compare, Draw original) {
        PoseStack.Pose before = poseStack.last();
        cache.begin(poseStack.last(), buffers, key, compare);
        recording = cache;
        records++;
        RECORDER.start(cache, buffers);
        try {
            original.draw(RECORDER);
        } catch (Throwable throwable) {
            cache.unsafe = true;
            throw throwable;
        } finally {
            RECORDER.stop();
            recording = null;
            if (poseStack.last() != before) {
                cache.unsafe = true;
            }
            cache.finish(frame);
        }
        return !cache.unsafe;
    }

    /** A batch is being drawn by the buffer source itself (RenderType#draw). */
    public static void flushBegin() {
        flushDepth++;
    }

    public static void flushEnd() {
        if (flushDepth > 0) {
            flushDepth--;
        }
    }

    /** Something drew directly (BufferUploader) while a renderer was being recorded. */
    public static void directDraw() {
        if (recording != null && flushDepth == 0) {
            recording.unsafe = true;
        }
    }

    public static boolean recording() {
        return recording != null;
    }

    // ---------------------------------------------------------------- recorded calls

    static final int OP_GET = 1, OP_VERTEX = 2, OP_COLOR4 = 3, OP_COLOR1 = 4, OP_UV = 5, OP_UV1 = 6, OP_OVERLAY = 7,
            OP_UV2 = 8, OP_LIGHT = 9, OP_NORMAL = 10, OP_BULK = 11, OP_PUSH = 12;

    public static final class Cache {
        private final Matrix4f inverse = new Matrix4f();
        private final Matrix3f inverseNormal = new Matrix3f();
        private final Matrix4f toNew = new Matrix4f();
        private MultiBufferSource buffers;
        private int key;
        private int frame = Integer.MIN_VALUE;
        private boolean valid;
        boolean still;
        boolean unsafe;
        private boolean compare;

        // current recording
        private int[] ops = new int[256];
        private int opLength;
        private java.nio.ByteBuffer raw = EMPTY;
        private int rawLength;
        private RenderType[] types = new RenderType[4];
        private VertexFormat[] formats = new VertexFormat[2];
        private int typeCount;
        private int formatCount;

        // previous recording, for the same-twice check
        private int[] prevOps = new int[0];
        private int prevOpLength;
        private java.nio.ByteBuffer prevRaw = EMPTY;
        private int prevRawLength;
        private RenderType[] prevTypes = new RenderType[0];
        private VertexFormat[] prevFormats = new VertexFormat[0];
        private int prevTypeCount;
        private int prevFormatCount;
        private boolean prevValid;
        private MultiBufferSource prevBuffers;
        private int prevKey;

        boolean usable(int now, int k, int seed, MultiBufferSource buffers, int key) {
            return valid && Math.floorMod(now + seed, k) != 0 && now - frame < k && this.buffers == buffers && this.key == key;
        }

        void begin(PoseStack.Pose pose, MultiBufferSource buffers, int key, boolean compare) {
            this.compare = compare;
            if (compare) {
                // keep the last recording to compare against: positions map old -> new through toNew
                prevValid = valid;
                prevBuffers = this.buffers;
                prevKey = this.key;
                if (valid) {
                    toNew.set(pose.pose()).mul(inverse);
                    int[] o = prevOps; prevOps = ops; ops = o.length >= 256 ? o : new int[256]; prevOpLength = opLength;
                    java.nio.ByteBuffer r = prevRaw; prevRaw = raw; raw = r; prevRawLength = rawLength;
                    RenderType[] t = prevTypes; prevTypes = types; types = t.length >= 4 ? t : new RenderType[4]; prevTypeCount = typeCount;
                    VertexFormat[] f = prevFormats; prevFormats = formats; formats = f.length >= 2 ? f : new VertexFormat[2]; prevFormatCount = formatCount;
                }
            }
            inverse.set(pose.pose()).invertAffine();
            inverseNormal.set(pose.normal()).invert();
            this.buffers = buffers;
            this.key = key;
            this.valid = false;
            this.still = false;
            this.unsafe = false;
            this.opLength = 0;
            this.rawLength = 0;
            Arrays.fill(types, null);
            this.typeCount = 0;
            this.formatCount = 0;
        }

        void finish(int now) {
            this.frame = now;
            this.valid = !unsafe && Float.isFinite(inverse.m00()) && Float.isFinite(inverseNormal.m00());
            this.still = valid && compare && prevValid && prevBuffers == buffers && prevKey == key && sameAsPrevious();
            if (!valid) {
                // drop references so nothing old is kept alive
                Arrays.fill(types, 0, typeCount, null);
                typeCount = 0;
                opLength = 0;
                rawLength = 0;
            }
        }

        // ---- writing

        private void grow(int more) {
            if (opLength + more > ops.length) {
                ops = Arrays.copyOf(ops, Math.max(opLength + more, ops.length * 2));
            }
        }

        int addType(RenderType type) {
            if (typeCount == types.length) {
                types = Arrays.copyOf(types, typeCount * 2);
            }
            types[typeCount] = type;
            grow(2);
            ops[opLength++] = OP_GET;
            ops[opLength++] = typeCount;
            return typeCount++;
        }

        void op(int op, int sink) {
            grow(2);
            ops[opLength++] = op;
            ops[opLength++] = sink;
        }

        void put(int value) {
            grow(1);
            ops[opLength++] = value;
        }

        void putF(float value) {
            put(Float.floatToRawIntBits(value));
        }

        void push(int sink, long pointer, int count, VertexFormat format) {
            int bytes = count * format.getVertexSize();
            if (rawLength + bytes > raw.capacity()) {
                java.nio.ByteBuffer bigger = java.nio.ByteBuffer.allocateDirect(Math.max(rawLength + bytes, raw.capacity() * 2));
                if (rawLength > 0) {
                    MemoryUtil.memCopy(MemoryUtil.memAddress0(raw), MemoryUtil.memAddress0(bigger), rawLength);
                }
                raw = bigger;
            }
            int formatIndex = -1;
            for (int i = 0; i < formatCount; i++) {
                if (formats[i] == format) {
                    formatIndex = i;
                    break;
                }
            }
            if (formatIndex < 0) {
                if (formatCount == formats.length) {
                    formats = Arrays.copyOf(formats, formatCount * 2);
                }
                formats[formatCount] = format;
                formatIndex = formatCount++;
            }
            MemoryUtil.memCopy(pointer, MemoryUtil.memAddress0(raw) + rawLength, bytes);
            op(OP_PUSH, sink);
            put(rawLength);
            put(count);
            put(formatIndex);
            rawLength += bytes;
        }

        // ---- same-twice check (block entities)

        private boolean sameAsPrevious() {
            if (opLength != prevOpLength || rawLength != prevRawLength || typeCount != prevTypeCount || formatCount != prevFormatCount) {
                return false;
            }
            for (int i = 0; i < typeCount; i++) {
                if (types[i] != prevTypes[i]) {
                    return false;
                }
            }
            for (int i = 0; i < formatCount; i++) {
                if (formats[i] != prevFormats[i]) {
                    return false;
                }
            }
            int[] a = ops, b = prevOps;
            int i = 0;
            while (i < opLength) {
                int op = a[i];
                if (b[i] != op || a[i + 1] != b[i + 1]) {
                    return false;
                }
                switch (op) {
                    case OP_GET -> i += 2;
                    case OP_VERTEX -> {
                        if (!near(b, i + 2, a, i + 2)) return false;
                        i += 5;
                    }
                    case OP_NORMAL -> i += 5; // normals follow the pose; the vertex positions already prove it is the same shape
                    case OP_COLOR4 -> {
                        if (!same(a, b, i + 2, 4)) return false;
                        i += 6;
                    }
                    case OP_COLOR1, OP_OVERLAY, OP_LIGHT -> {
                        if (a[i + 2] != b[i + 2]) return false;
                        i += 3;
                    }
                    case OP_UV, OP_UV1, OP_UV2 -> {
                        if (!same(a, b, i + 2, 2)) return false;
                        i += 4;
                    }
                    case OP_BULK -> {
                        if (!near(b, i + 2, a, i + 2) || !same(a, b, i + 5, 5)) return false;
                        i += 13;
                    }
                    case OP_PUSH -> {
                        if (a[i + 2] != b[i + 2] || a[i + 3] != b[i + 3] || a[i + 4] != b[i + 4]) return false;
                        if (!sameRaw(a[i + 2], a[i + 3], formats[a[i + 4]])) return false;
                        i += 5;
                    }
                    default -> {
                        return false;
                    }
                }
            }
            return true;
        }

        private static boolean same(int[] a, int[] b, int from, int count) {
            for (int j = 0; j < count; j++) {
                if (a[from + j] != b[from + j]) {
                    return false;
                }
            }
            return true;
        }

        private boolean near(int[] old, int o, int[] now, int n) {
            float x = Float.intBitsToFloat(old[o]), y = Float.intBitsToFloat(old[o + 1]), z = Float.intBitsToFloat(old[o + 2]);
            return nearMapped(x, y, z, Float.intBitsToFloat(now[n]), Float.intBitsToFloat(now[n + 1]), Float.intBitsToFloat(now[n + 2]));
        }

        private boolean nearMapped(float x, float y, float z, float nx, float ny, float nz) {
            Matrix4f m = toNew;
            float tolerance = 1.0E-4F * (Math.abs(nx) + Math.abs(ny) + Math.abs(nz) + 1.0F);
            return Math.abs(m.m00() * x + m.m10() * y + m.m20() * z + m.m30() - nx) <= tolerance
                    && Math.abs(m.m01() * x + m.m11() * y + m.m21() * z + m.m31() - ny) <= tolerance
                    && Math.abs(m.m02() * x + m.m12() * y + m.m22() * z + m.m32() - nz) <= tolerance;
        }

        private boolean sameRaw(int offset, int count, VertexFormat format) {
            int stride = format.getVertexSize();
            int position = format.contains(VertexFormatElement.POSITION) ? format.getOffset(VertexFormatElement.POSITION) : -1;
            int normal = format.contains(VertexFormatElement.NORMAL) ? format.getOffset(VertexFormatElement.NORMAL) : -1;
            if (position < 0) {
                return false;
            }
            long a = MemoryUtil.memAddress0(raw), b = MemoryUtil.memAddress0(prevRaw);
            for (int v = 0; v < count; v++) {
                long base = offset + (long) v * stride;
                if (!nearMapped(MemoryUtil.memGetFloat(b + base + position), MemoryUtil.memGetFloat(b + base + position + 4),
                        MemoryUtil.memGetFloat(b + base + position + 8), MemoryUtil.memGetFloat(a + base + position),
                        MemoryUtil.memGetFloat(a + base + position + 4), MemoryUtil.memGetFloat(a + base + position + 8))) {
                    return false;
                }
                for (int j = 0; j < stride; j++) {
                    if (j >= position && j < position + 12 || normal >= 0 && j >= normal && j < normal + 4) {
                        continue;
                    }
                    if (MemoryUtil.memGetByte(a + base + j) != MemoryUtil.memGetByte(b + base + j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        // ---- replay

        void replay(PoseStack poseStack, MultiBufferSource buffers) {
            PoseStack.Pose pose = poseStack.last();
            Matrix4f delta = DELTA.set(pose.pose()).mul(inverse);
            Matrix3f deltaNormal = DELTA_NORMAL.set(pose.normal()).mul(inverseNormal);
            VertexConsumer[] consumers = new VertexConsumer[typeCount];
            int[] o = ops;
            int i = 0;
            while (i < opLength) {
                int op = o[i];
                int sink = o[i + 1];
                switch (op) {
                    case OP_GET -> {
                        consumers[sink] = buffers.getBuffer(types[sink]);
                        i += 2;
                    }
                    case OP_VERTEX -> {
                        float x = f(o, i + 2), y = f(o, i + 3), z = f(o, i + 4);
                        consumers[sink].addVertex(tx(delta, x, y, z), ty(delta, x, y, z), tz(delta, x, y, z));
                        i += 5;
                    }
                    case OP_COLOR4 -> {
                        consumers[sink].setColor(o[i + 2], o[i + 3], o[i + 4], o[i + 5]);
                        i += 6;
                    }
                    case OP_COLOR1 -> {
                        consumers[sink].setColor(o[i + 2]);
                        i += 3;
                    }
                    case OP_UV -> {
                        consumers[sink].setUv(f(o, i + 2), f(o, i + 3));
                        i += 4;
                    }
                    case OP_UV1 -> {
                        consumers[sink].setUv1(o[i + 2], o[i + 3]);
                        i += 4;
                    }
                    case OP_OVERLAY -> {
                        consumers[sink].setOverlay(o[i + 2]);
                        i += 3;
                    }
                    case OP_UV2 -> {
                        consumers[sink].setUv2(o[i + 2], o[i + 3]);
                        i += 4;
                    }
                    case OP_LIGHT -> {
                        consumers[sink].setLight(o[i + 2]);
                        i += 3;
                    }
                    case OP_NORMAL -> {
                        float x = f(o, i + 2), y = f(o, i + 3), z = f(o, i + 4);
                        consumers[sink].setNormal(nx(deltaNormal, x, y, z), ny(deltaNormal, x, y, z), nz(deltaNormal, x, y, z));
                        i += 5;
                    }
                    case OP_BULK -> {
                        float x = f(o, i + 2), y = f(o, i + 3), z = f(o, i + 4);
                        float nx = f(o, i + 10), ny = f(o, i + 11), nz = f(o, i + 12);
                        consumers[sink].addVertex(tx(delta, x, y, z), ty(delta, x, y, z), tz(delta, x, y, z), o[i + 5],
                                f(o, i + 6), f(o, i + 7), o[i + 8], o[i + 9],
                                nx(deltaNormal, nx, ny, nz), ny(deltaNormal, nx, ny, nz), nz(deltaNormal, nx, ny, nz));
                        i += 13;
                    }
                    case OP_PUSH -> {
                        replayRaw(consumers[sink], o[i + 2], o[i + 3], formats[o[i + 4]], delta, deltaNormal);
                        i += 5;
                    }
                    default -> throw new IllegalStateException("Broken mesh record");
                }
            }
        }

        private void replayRaw(VertexConsumer consumer, int offset, int count, VertexFormat format, Matrix4f delta, Matrix3f deltaNormal) {
            int stride = format.getVertexSize();
            int bytes = count * stride;
            int position = format.getOffset(VertexFormatElement.POSITION);
            int normal = format.contains(VertexFormatElement.NORMAL) ? format.getOffset(VertexFormatElement.NORMAL) : -1;
            if (SCRATCH.capacity() < bytes) {
                SCRATCH = java.nio.ByteBuffer.allocateDirect(Math.max(bytes, SCRATCH.capacity() * 2));
            }
            try (MemoryStack stack = MemoryStack.stackPush()) {
                long target = MemoryUtil.memAddress0(SCRATCH);
                MemoryUtil.memCopy(MemoryUtil.memAddress0(raw) + offset, target, bytes);
                for (int v = 0; v < count; v++) {
                    long vertex = target + (long) v * stride;
                    long p = vertex + position;
                    float x = MemoryUtil.memGetFloat(p), y = MemoryUtil.memGetFloat(p + 4), z = MemoryUtil.memGetFloat(p + 8);
                    MemoryUtil.memPutFloat(p, tx(delta, x, y, z));
                    MemoryUtil.memPutFloat(p + 4, ty(delta, x, y, z));
                    MemoryUtil.memPutFloat(p + 8, tz(delta, x, y, z));
                    if (normal >= 0) {
                        long q = vertex + normal;
                        float a = MemoryUtil.memGetByte(q) / 127.0F, b = MemoryUtil.memGetByte(q + 1) / 127.0F, c = MemoryUtil.memGetByte(q + 2) / 127.0F;
                        MemoryUtil.memPutByte(q, normByte(nx(deltaNormal, a, b, c)));
                        MemoryUtil.memPutByte(q + 1, normByte(ny(deltaNormal, a, b, c)));
                        MemoryUtil.memPutByte(q + 2, normByte(nz(deltaNormal, a, b, c)));
                    }
                }
                if (!(SODIUM && SodiumPush.push(consumer, stack, target, count, format))) {
                    decode(consumer, format, target, count);
                }
            }
        }

        private static byte normByte(float value) {
            return (byte) (int) (Math.max(-1.0F, Math.min(1.0F, value)) * 127.0F);
        }

        private static void decode(VertexConsumer consumer, VertexFormat format, long data, int count) {
            int stride = format.getVertexSize();
            int position = format.getOffset(VertexFormatElement.POSITION);
            int color = format.contains(VertexFormatElement.COLOR) ? format.getOffset(VertexFormatElement.COLOR) : -1;
            int uv0 = format.contains(VertexFormatElement.UV0) ? format.getOffset(VertexFormatElement.UV0) : -1;
            int uv1 = format.contains(VertexFormatElement.UV1) ? format.getOffset(VertexFormatElement.UV1) : -1;
            int uv2 = format.contains(VertexFormatElement.UV2) ? format.getOffset(VertexFormatElement.UV2) : -1;
            int normal = format.contains(VertexFormatElement.NORMAL) ? format.getOffset(VertexFormatElement.NORMAL) : -1;
            for (int v = 0; v < count; v++) {
                long vertex = data + (long) v * stride;
                consumer.addVertex(MemoryUtil.memGetFloat(vertex + position), MemoryUtil.memGetFloat(vertex + position + 4),
                        MemoryUtil.memGetFloat(vertex + position + 8));
                if (color >= 0) {
                    consumer.setColor(MemoryUtil.memGetByte(vertex + color) & 0xFF, MemoryUtil.memGetByte(vertex + color + 1) & 0xFF,
                            MemoryUtil.memGetByte(vertex + color + 2) & 0xFF, MemoryUtil.memGetByte(vertex + color + 3) & 0xFF);
                }
                if (uv0 >= 0) {
                    consumer.setUv(MemoryUtil.memGetFloat(vertex + uv0), MemoryUtil.memGetFloat(vertex + uv0 + 4));
                }
                if (uv1 >= 0) {
                    consumer.setUv1(MemoryUtil.memGetShort(vertex + uv1), MemoryUtil.memGetShort(vertex + uv1 + 2));
                }
                if (uv2 >= 0) {
                    consumer.setUv2(MemoryUtil.memGetShort(vertex + uv2), MemoryUtil.memGetShort(vertex + uv2 + 2));
                }
                if (normal >= 0) {
                    consumer.setNormal(MemoryUtil.memGetByte(vertex + normal) / 127.0F, MemoryUtil.memGetByte(vertex + normal + 1) / 127.0F,
                            MemoryUtil.memGetByte(vertex + normal + 2) / 127.0F);
                }
            }
        }

        private static float f(int[] o, int at) {
            return Float.intBitsToFloat(o[at]);
        }

        private static float tx(Matrix4f m, float x, float y, float z) {
            return m.m00() * x + m.m10() * y + m.m20() * z + m.m30();
        }

        private static float ty(Matrix4f m, float x, float y, float z) {
            return m.m01() * x + m.m11() * y + m.m21() * z + m.m31();
        }

        private static float tz(Matrix4f m, float x, float y, float z) {
            return m.m02() * x + m.m12() * y + m.m22() * z + m.m32();
        }

        private static float nx(Matrix3f m, float x, float y, float z) {
            return m.m00 * x + m.m10 * y + m.m20 * z;
        }

        private static float ny(Matrix3f m, float x, float y, float z) {
            return m.m01 * x + m.m11 * y + m.m21 * z;
        }

        private static float nz(Matrix3f m, float x, float y, float z) {
            return m.m02 * x + m.m12 * y + m.m22 * z;
        }
    }

    // ---------------------------------------------------------------- recorder

    private static final class Recorder extends MultiBufferSource.BufferSource {
        private MultiBufferSource delegate;
        private Cache cache;
        private Sink[] sinks = new Sink[8];
        private int used;

        Recorder() {
            super(new ByteBufferBuilder(64), new LinkedHashMap<>());
        }

        void start(Cache cache, MultiBufferSource delegate) {
            this.cache = cache;
            this.delegate = delegate;
            this.used = 0;
        }

        void stop() {
            for (int i = 0; i < used; i++) {
                sinks[i].cache = null;
            }
            this.cache = null;
            this.delegate = null;
        }

        @Override
        public VertexConsumer getBuffer(RenderType type) {
            VertexConsumer target = delegate.getBuffer(type);
            Cache cache = this.cache;
            if (cache == null) {
                return target;
            }
            if (target.getClass() != BufferBuilder.class) {
                // only plain buffers: anything wrapping them may do more than store vertices
                cache.unsafe = true;
                return target;
            }
            if (used == sinks.length) {
                sinks = Arrays.copyOf(sinks, used * 2);
            }
            Sink sink = sinks[used];
            if (sink == null) {
                sink = sinks[used] = SODIUM ? SodiumPush.newSink() : new Sink();
            }
            used++;
            sink.cache = cache;
            sink.delegate = target;
            sink.id = cache.addType(type);
            return sink;
        }

        @Override
        public void endLastBatch() {
            if (cache != null) {
                cache.unsafe = true;
            }
            if (delegate instanceof MultiBufferSource.BufferSource source) {
                source.endLastBatch();
            }
        }

        @Override
        public void endBatch() {
            if (cache != null) {
                cache.unsafe = true;
            }
            if (delegate instanceof MultiBufferSource.BufferSource source) {
                source.endBatch();
            }
        }

        @Override
        public void endBatch(RenderType type) {
            if (cache != null) {
                cache.unsafe = true;
            }
            if (delegate instanceof MultiBufferSource.BufferSource source) {
                source.endBatch(type);
            }
        }
    }

    /** Forwards every call to the real buffer and writes it down. */
    public static class Sink implements VertexConsumer {
        Cache cache;
        VertexConsumer delegate;
        int id;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            delegate.addVertex(x, y, z);
            Cache c = cache;
            if (c != null) {
                c.op(OP_VERTEX, id);
                c.putF(x);
                c.putF(y);
                c.putF(z);
            }
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            delegate.setColor(r, g, b, a);
            Cache c = cache;
            if (c != null) {
                c.op(OP_COLOR4, id);
                c.put(r);
                c.put(g);
                c.put(b);
                c.put(a);
            }
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            delegate.setColor(argb);
            Cache c = cache;
            if (c != null) {
                c.op(OP_COLOR1, id);
                c.put(argb);
            }
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            delegate.setUv(u, v);
            Cache c = cache;
            if (c != null) {
                c.op(OP_UV, id);
                c.putF(u);
                c.putF(v);
            }
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            delegate.setUv1(u, v);
            Cache c = cache;
            if (c != null) {
                c.op(OP_UV1, id);
                c.put(u);
                c.put(v);
            }
            return this;
        }

        @Override
        public VertexConsumer setOverlay(int overlay) {
            delegate.setOverlay(overlay);
            Cache c = cache;
            if (c != null) {
                c.op(OP_OVERLAY, id);
                c.put(overlay);
            }
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            delegate.setUv2(u, v);
            Cache c = cache;
            if (c != null) {
                c.op(OP_UV2, id);
                c.put(u);
                c.put(v);
            }
            return this;
        }

        @Override
        public VertexConsumer setLight(int light) {
            delegate.setLight(light);
            Cache c = cache;
            if (c != null) {
                c.op(OP_LIGHT, id);
                c.put(light);
            }
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            delegate.setNormal(x, y, z);
            Cache c = cache;
            if (c != null) {
                c.op(OP_NORMAL, id);
                c.putF(x);
                c.putF(y);
                c.putF(z);
            }
            return this;
        }

        @Override
        public void addVertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
            delegate.addVertex(x, y, z, color, u, v, overlay, light, nx, ny, nz);
            Cache c = cache;
            if (c != null) {
                c.op(OP_BULK, id);
                c.putF(x);
                c.putF(y);
                c.putF(z);
                c.put(color);
                c.putF(u);
                c.putF(v);
                c.put(overlay);
                c.put(light);
                c.putF(nx);
                c.putF(ny);
                c.putF(nz);
            }
        }

        @Override
        public VertexConsumer misc(VertexFormatElement element, int... data) {
            delegate.misc(element, data);
            if (cache != null) {
                cache.unsafe = true;
            }
            return this;
        }
    }

    /** Iris shader pack check without a hard dependency. */
    static final class IrisCheck {
        private static java.lang.invoke.MethodHandle inUse;
        private static Object api;
        private static boolean looked;

        static boolean shaderPackInUse() {
            if (!looked) {
                looked = true;
                try {
                    Class<?> c = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                    api = c.getMethod("getInstance").invoke(null);
                    inUse = java.lang.invoke.MethodHandles.publicLookup().findVirtual(c, "isShaderPackInUse",
                            java.lang.invoke.MethodType.methodType(boolean.class));
                } catch (Throwable ignored) {
                    inUse = null;
                }
            }
            if (inUse == null) {
                return false;
            }
            try {
                return (boolean) inUse.invoke(api);
            } catch (Throwable t) {
                return true;
            }
        }
    }
}
