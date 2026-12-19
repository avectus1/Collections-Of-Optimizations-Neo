package com.misanthropy.collections_of_optimizations.core;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Cognition's infection result per block. Cognition finds it by testing every infecting recipe against the block
 * each time a bibliophage block spreads. The answer only depends on the recipes, so it is kept per recipe manager
 * and recipe generation (bumped whenever recipes are loaded or replaced).
 */
public final class CognitionInfectionCache {
    private static final Object MISS = new Object();
    private static volatile int generation = 1;
    private static volatile Slot slot;

    private CognitionInfectionCache() {
    }

    public static void invalidate() {
        generation++;
    }

    public static boolean isMiss(Object value) {
        return value == MISS;
    }

    public static Object lookup(RecipeManager manager, Block block) {
        Map<Block, Object> map = map(manager);
        return map == null ? null : map.get(block);
    }

    public static void store(RecipeManager manager, Block block, BlockState result) {
        Map<Block, Object> map = map(manager);
        if (map != null) {
            map.put(block, result == null ? MISS : result);
        }
    }

    private static Map<Block, Object> map(RecipeManager manager) {
        if (manager == null) {
            return null;
        }
        int gen = generation;
        Slot current = slot;
        if (current != null && current.gen == gen && current.manager.get() == manager) {
            return current.map;
        }
        Slot fresh = new Slot(manager, gen);
        slot = fresh;
        return fresh.map;
    }

    private static final class Slot {
        final WeakReference<RecipeManager> manager;
        final int gen;
        final Map<Block, Object> map = new ConcurrentHashMap<>();

        Slot(RecipeManager manager, int gen) {
            this.manager = new WeakReference<>(manager);
            this.gen = gen;
        }
    }
}
