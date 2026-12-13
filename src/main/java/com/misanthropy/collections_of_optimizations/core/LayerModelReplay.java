package com.misanthropy.collections_of_optimizations.core;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import net.minecraft.client.model.EntityModel;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * Villager outfits (biome, profession, level badge) each draw the whole villager model again with the exact same pose,
 * light and colour, only into a different texture. Record the finished vertices of the first pass, as Sodium's bulk
 * model writer emits them, and copy them into the other outfit buffers instead of walking and transforming every bone
 * again. A model that writes a vertex one call at a time (a mod drawing bones itself) is never recorded and is
 * remembered as not replayable. Render thread only. Ported from Collections of Optimizations 6.0.12.
 */
public final class LayerModelReplay implements VertexConsumer, VertexBufferWriter {
    private static final boolean ETF_LOADED = net.neoforged.fml.ModList.get().isLoaded("entity_texture_features");
    private static final LayerModelReplay RECORDER = new LayerModelReplay();
    private static final Set<Class<?>> UNREPLAYABLE = Collections.newSetFromMap(new IdentityHashMap<>());
    private static final Matrix4f POSE = new Matrix4f();
    private static final Matrix3f NORMAL = new Matrix3f();

    private static boolean active;
    private static boolean recorded;
    private static EntityModel<?> model;
    private static Object entity;
    private static int light;
    private static int overlay;
    private static int color;

    private long ptr;
    private int capacity;
    private int bytes;
    private int count;
    private VertexFormat format;
    private boolean invalid;

    private LayerModelReplay() {
    }

    public static boolean isActive() {
        return active;
    }

    public static void begin() {
        active = true;
        recorded = false;
        model = null;
        entity = null;
    }

    /** Forget the recording, so the next pass draws for real (the model changed between passes). */
    public static void invalidate() {
        recorded = false;
    }

    public static void end() {
        active = false;
        recorded = false;
        model = null;
        entity = null;
    }

    /** Draws the model into the consumer, from the recording when the last pass matches. False means "draw it yourself". */
    public static boolean render(EntityModel<?> layerModel, Object layerEntity, PoseStack poseStack, VertexConsumer consumer,
                                 int packedLight, int packedOverlay, int packedColor) {
        if (!active) {
            return false;
        }
        VertexBufferWriter target = VertexBufferWriter.tryOf(consumer);
        if (target == null || UNREPLAYABLE.contains(layerModel.getClass()) || ETF_LOADED && EtfOverlay.overlaid(consumer)) {
            return false;
        }
        PoseStack.Pose pose = poseStack.last();
        boolean same = recorded && model == layerModel && entity == layerEntity && light == packedLight
                && overlay == packedOverlay && color == packedColor
                && POSE.equals(pose.pose()) && NORMAL.equals(pose.normal());
        LayerModelReplay recorder = RECORDER;
        if (!same) {
            recorder.bytes = 0;
            recorder.count = 0;
            recorder.format = null;
            recorder.invalid = false;
            layerModel.renderToBuffer(poseStack, recorder, packedLight, packedOverlay, packedColor);
            if (recorder.invalid || recorder.count == 0) {
                recorded = false;
                if (recorder.invalid) {
                    UNREPLAYABLE.add(layerModel.getClass());
                }
                // nothing went into the real buffer yet, so the caller draws this pass the normal way
                return false;
            }
            recorded = true;
            model = layerModel;
            entity = layerEntity;
            light = packedLight;
            overlay = packedOverlay;
            color = packedColor;
            POSE.set(pose.pose());
            NORMAL.set(pose.normal());
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VertexBufferWriter.copyInto(target, stack, recorder.ptr, recorder.count, recorder.format);
        }
        return true;
    }

    /** Sodium 0.8.13 and older name this method push, 0.8.14 renamed it sodium$push. Both are implemented. */
    public void push(MemoryStack stack, long src, int vertices, VertexFormat vertexFormat) {
        this.sodium$push(stack, src, vertices, vertexFormat);
    }

    public void sodium$push(MemoryStack stack, long src, int vertices, VertexFormat vertexFormat) {
        if (this.format != null && this.format != vertexFormat) {
            this.invalid = true;
            return;
        }
        this.format = vertexFormat;
        int size = vertices * vertexFormat.getVertexSize();
        if (this.bytes + size > this.capacity) {
            int grown = Math.max(Math.max(this.capacity * 2, this.bytes + size), 16384);
            this.ptr = this.ptr == 0L ? MemoryUtil.nmemAlloc(grown) : MemoryUtil.nmemRealloc(this.ptr, grown);
            this.capacity = grown;
        }
        MemoryUtil.memCopy(src, this.ptr + this.bytes, size);
        this.bytes += size;
        this.count += vertices;
    }

    // Any vertex written one call at a time means the model does not go through Sodium's bulk path: give up on it.

    @Override
    public VertexConsumer addVertex(float x, float y, float z) {
        this.invalid = true;
        return this;
    }

    @Override
    public VertexConsumer setColor(int red, int green, int blue, int alpha) {
        this.invalid = true;
        return this;
    }

    @Override
    public VertexConsumer setUv(float u, float v) {
        this.invalid = true;
        return this;
    }

    @Override
    public VertexConsumer setUv1(int u, int v) {
        this.invalid = true;
        return this;
    }

    @Override
    public VertexConsumer setUv2(int u, int v) {
        this.invalid = true;
        return this;
    }

    @Override
    public VertexConsumer setNormal(float x, float y, float z) {
        this.invalid = true;
        return this;
    }
}
