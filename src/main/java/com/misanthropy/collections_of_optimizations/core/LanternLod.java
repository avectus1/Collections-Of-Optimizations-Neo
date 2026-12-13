package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Far hanging lanterns go back into the chunk mesh as plain blocks instead of being drawn one by one each frame.
 * The chunk mesher decides near or far from the camera when it builds a section and records it here; the
 * lantern renderer skips lanterns that were meshed as far, and asks for one rebuild when a lantern crosses the
 * line (with a margin, so standing on the line doesn't rebuild every frame).
 */
public final class LanternLod {
    private static final int MARGIN = 8;

    /** Position being meshed by this thread's Sodium block renderer. */
    public static final ThreadLocal<BlockPos> MESH_POS = new ThreadLocal<>();
    /** Block the Sodium mesher on this thread read last. */
    public static final ThreadLocal<int[]> MESH_XYZ = ThreadLocal.withInitial(() -> new int[3]);
    /** Depth of Sodium chunk meshing on this thread. */
    public static final ThreadLocal<int[]> MESHING = ThreadLocal.withInitial(() -> new int[1]);

    /** Lantern position -> whether its current mesh draws it as a plain block. */
    private static final ConcurrentHashMap<Long, Boolean> MESHED_FAR = new ConcurrentHashMap<>();
    private static final Set<Long> PENDING = ConcurrentHashMap.newKeySet();

    private static volatile double camX, camZ;
    private static volatile boolean cameraKnown;
    private static Object level;

    private LanternLod() {}

    public static boolean enabled() {
        return CoOConfig.swinginglanternsStaticBeyond > 0 && cameraKnown;
    }

    public static boolean isHangingLantern(BlockState state) {
        return state.hasProperty(LanternBlock.HANGING) && state.getValue(LanternBlock.HANGING);
    }

    public static boolean meshing() {
        return MESHING.get()[0] > 0;
    }

    public static void camera(Object currentLevel, double x, double z) {
        if (currentLevel != level) {
            level = currentLevel;
            MESHED_FAR.clear();
            PENDING.clear();
        }
        camX = x;
        camZ = z;
        cameraKnown = true;
    }

    private static double flatDistanceSq(int x, int z) {
        double dx = x + 0.5 - camX, dz = z + 0.5 - camZ;
        return dx * dx + dz * dz;
    }

    /** Decision used while meshing. */
    public static boolean far(int x, int z) {
        int d = CoOConfig.swinginglanternsStaticBeyond;
        return d > 0 && cameraKnown && flatDistanceSq(x, z) > (double) d * d;
    }

    public static void recordMeshed(BlockPos pos, boolean far) {
        long key = pos.asLong();
        MESHED_FAR.put(key, far);
        PENDING.remove(key);
    }

    /** Called from the lantern renderer; true means skip drawing it (the mesh already shows it). */
    public static boolean skipRender(BlockPos pos) {
        long key = pos.asLong();
        Boolean meshedFar = MESHED_FAR.get(key);
        int d = CoOConfig.swinginglanternsStaticBeyond;
        if (meshedFar == null) return false;
        double distSq = flatDistanceSq(pos.getX(), pos.getZ());
        if (meshedFar) {
            double near = Math.max(0, d - MARGIN);
            if (d <= 0 || distSq < near * near) rebuild(pos, key);
            return true;
        }
        if (d > 0) {
            double farther = d + MARGIN;
            if (distSq > farther * farther) rebuild(pos, key);
        }
        return false;
    }

    private static void rebuild(BlockPos pos, long key) {
        if (!PENDING.add(key)) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.levelRenderer == null) return;
        int sx = pos.getX() >> 4, sz = pos.getZ() >> 4;
        // the lantern's section and the ones above it, where its chain hangs from
        for (int sy = (pos.getY() >> 4) - 1; sy <= (pos.getY() + 24) >> 4; sy++) {
            mc.levelRenderer.setSectionDirty(sx, sy, sz);
        }
    }
}
