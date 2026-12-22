package com.misanthropy.collections_of_optimizations.core;

import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

/**
 * More Culling asks, for every block face it meshes, whether the neighbour "can't be culled against". The answer
 * only depends on the neighbour's block state and the side (its own block code, or the block tag for "don't cull"),
 * so each block state keeps its answers for the six sides in one int:
 * bits 0-5 say which sides are known, bits 6-11 hold the answers, bits 12-31 the generation they were made in.
 * A new generation starts whenever tags reload or the world renderer reloads (graphics or More Culling settings
 * changed), which makes every stored answer stale.
 */
public final class MoreCullingCantCull {
    private static final int GENERATION_MASK = 0xFFFFF;
    private static volatile int generation = 1;

    private MoreCullingCantCull() {
    }

    public interface Holder {
        int coo$cantCullBits();

        void coo$cantCullBits(int bits);
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(MoreCullingCantCull::onTagsUpdated);
    }

    private static void onTagsUpdated(TagsUpdatedEvent event) {
        bump();
    }

    public static int generation() {
        return generation;
    }

    public static void bump() {
        int next = (generation + 1) & GENERATION_MASK;
        generation = next == 0 ? 1 : next;
    }

    /** Stored answer for this side, or -1 if there is none for the current generation. */
    public static int get(Holder holder, int side) {
        int bits = holder.coo$cantCullBits();
        if (bits >>> 12 != generation || (bits >>> side & 1) == 0) {
            return -1;
        }
        return bits >>> (6 + side) & 1;
    }

    public static void put(Holder holder, int side, boolean value) {
        int gen = generation;
        int bits = holder.coo$cantCullBits();
        if (bits >>> 12 != gen) {
            bits = gen << 12;
        }
        bits |= 1 << side;
        if (value) {
            bits |= 1 << (6 + side);
        }
        holder.coo$cantCullBits(bits);
    }
}
