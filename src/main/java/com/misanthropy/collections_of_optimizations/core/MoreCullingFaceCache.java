package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

/**
 * More Culling's face test between two block states on one side. Its answer only depends on the two states and the
 * side (the shapes they show on that side and the "can't cull against" answer), but More Culling looks it up in a
 * shared least-recently-used map that builds a key object and reorders the map on every face it meshes. This is a
 * small per-thread table in front of it, matched by identity. Answers go stale together with
 * {@link MoreCullingCantCull}'s generation (tags or world renderer reloaded).
 */
public final class MoreCullingFaceCache {
    private static final int SIZE = 2048;
    private static final ThreadLocal<MoreCullingFaceCache> LOCAL = ThreadLocal.withInitial(MoreCullingFaceCache::new);

    private final BlockState[] self = new BlockState[SIZE];
    private final BlockState[] other = new BlockState[SIZE];
    /** Side ordinal + 1 in bits 0-3, answer in bit 4; 0 = empty. */
    private final byte[] packed = new byte[SIZE];
    private int generation = -1;
    public boolean computing;

    public static MoreCullingFaceCache get() {
        return LOCAL.get();
    }

    private static int slot(BlockState a, BlockState b, Direction side) {
        int h = System.identityHashCode(a) * 31 + System.identityHashCode(b);
        h = h * 8 + side.ordinal();
        h ^= h >>> 15;
        return h & (SIZE - 1);
    }

    /** 1 or 0 for a stored answer, -1 if there is none. */
    public int lookup(BlockState a, BlockState b, Direction side) {
        int gen = MoreCullingCantCull.generation();
        if (gen != generation) {
            java.util.Arrays.fill(packed, (byte) 0);
            java.util.Arrays.fill(self, null);
            java.util.Arrays.fill(other, null);
            generation = gen;
            return -1;
        }
        int i = slot(a, b, side);
        int p = packed[i];
        if (p != 0 && self[i] == a && other[i] == b && (p & 15) == side.ordinal() + 1) {
            return (p >> 4) & 1;
        }
        return -1;
    }

    public void store(BlockState a, BlockState b, Direction side, boolean value) {
        int i = slot(a, b, side);
        self[i] = a;
        other[i] = b;
        packed[i] = (byte) ((side.ordinal() + 1) | (value ? 16 : 0));
    }
}
