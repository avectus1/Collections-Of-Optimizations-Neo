package com.misanthropy.collections_of_optimizations.core;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.HashMap;
import java.util.Map;
import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Climate.TargetPoint;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Biolith's two-best biome search ({@code biolith$searchTreeGet}) over CoO's flat copy of the biome tree.
 * It walks the tree in exactly Biolith's order with exactly its pruning and tie rules, so it finds the same
 * best and second-best biomes, but without the iterator objects, the 64-slot stack array, the four thread
 * local lookups and the Optional per biome comparison that Biolith pays on every lookup. A tree only uses it
 * after it matched Biolith's own search on a few thousand lookups.
 */
public final class BiolithFlatSearch {
    private static final Logger LOGGER = LogManager.getLogger("collections_of_optimizations");
    public static final BiolithFlatSearch UNUSABLE = new BiolithFlatSearch();
    private static final int CHECKS = 4096;
    private static MethodHandle one;
    private static MethodHandle two;
    private static boolean handlesBroken;

    private final FlatClimateTree flat;
    private final int[] biome;
    private final int depthLimit;
    private final ThreadLocal<State> states;

    private static final class State {
        final long[] t = new long[7];
        int[] pos;
        int[] end;
        int ultimate = -1;
        int penultimate = -1;

        State(int depth) {
            this.pos = new int[depth];
            this.end = new int[depth];
        }
    }

    private BiolithFlatSearch() {
        this.flat = null;
        this.biome = null;
        this.depthLimit = 0;
        this.states = null;
    }

    private BiolithFlatSearch(FlatClimateTree flat, int[] biome, int depth) {
        this.flat = flat;
        this.biome = biome;
        this.depthLimit = depth;
        this.states = ThreadLocal.withInitial(() -> new State(depth));
    }

    public boolean usable() {
        return this != UNUSABLE;
    }

    /**
     * @param biolithSearch Biolith's own search on this tree, used only to check the copy before it is trusted
     */
    public static BiolithFlatSearch build(Object tree, Object metric, BiFunction<TargetPoint, Object, Object> biolithSearch) {
        try {
            if (!handles()) return UNUSABLE;
            FlatClimateTree flat = FlatClimateTree.build(tree, metric);
            if (!flat.usable() || !flat.acceptsMetric(metric)) return UNUSABLE;
            int n = flat.nodeCount();
            int[] biome = new int[n];
            Map<ResourceLocation, Integer> ids = new HashMap<>();
            for (int i = 0; i < n; i++) {
                if (flat.childCountOf(i) != 0) {
                    biome[i] = -1;
                    continue;
                }
                if (!(flat.valueAt(i) instanceof Holder<?> holder) || holder.unwrapKey().isEmpty()) return UNUSABLE;
                ResourceLocation id = holder.unwrapKey().get().location();
                Integer known = ids.get(id);
                if (known == null) {
                    known = ids.size();
                    ids.put(id, known);
                }
                biome[i] = known;
            }
            // Biolith keeps 64 stack slots; a deeper tree would make Biolith itself fail, so leave those alone.
            int depth = depth(flat, 0);
            if (depth > 63) return UNUSABLE;
            BiolithFlatSearch search = new BiolithFlatSearch(flat, biome, 64);
            if (!search.matchesBiolith(metric, biolithSearch)) {
                LOGGER.warn("Biolith biome search copy disagreed with Biolith on a {} entry biome tree, that tree keeps Biolith's own search", n);
                return UNUSABLE;
            }
            return search;
        } catch (Throwable t) {
            LOGGER.warn("Faster Biolith biome search is off for one biome tree", t);
            return UNUSABLE;
        }
    }

    private static int depth(FlatClimateTree flat, int node) {
        int count = flat.childCountOf(node);
        if (count == 0) return 0;
        int first = flat.firstChildOf(node), best = 0;
        for (int c = first; c < first + count; c++) best = Math.max(best, depth(flat, c));
        return best + 1;
    }

    private static synchronized boolean handles() {
        if (one != null) return true;
        if (handlesBroken) return false;
        try {
            Class<?> nodes = Class.forName("com.terraformersmc.biolith.api.biome.BiolithFittestNodes");
            Class<?> leaf = Class.forName("net.minecraft.world.level.biome.Climate$RTree$Leaf");
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            one = lookup.findConstructor(nodes, MethodType.methodType(void.class, leaf, long.class))
                    .asType(MethodType.methodType(Object.class, Object.class, long.class));
            two = lookup.findConstructor(nodes, MethodType.methodType(void.class, leaf, long.class, leaf, long.class))
                    .asType(MethodType.methodType(Object.class, Object.class, long.class, Object.class, long.class));
            return true;
        } catch (Throwable t) {
            handlesBroken = true;
            LOGGER.warn("Faster Biolith biome search is off, Biolith's result type did not look as expected", t);
            return false;
        }
    }

    public Object search(TargetPoint point) {
        State s = this.states.get();
        long[] t = s.t;
        t[0] = point.temperature();
        t[1] = point.humidity();
        t[2] = point.continentalness();
        t[3] = point.erosion();
        t[4] = point.depth();
        t[5] = point.weirdness();
        t[6] = 0L;
        FlatClimateTree flat = this.flat;
        int[] biome = this.biome;

        int ultimate = s.ultimate, penultimate = s.penultimate;
        long ultimateDistance = ultimate >= 0 ? flat.distanceTo(ultimate, t) : Long.MAX_VALUE;
        long penultimateDistance = penultimate >= 0 ? flat.distanceTo(penultimate, t) : Long.MAX_VALUE;
        if (ultimateDistance > penultimateDistance) {
            int ti = ultimate; ultimate = penultimate; penultimate = ti;
            long td = ultimateDistance; ultimateDistance = penultimateDistance; penultimateDistance = td;
        }

        if (flat.childCountOf(0) == 0) {
            // A lone leaf root: Biolith answers it without touching its remembered nodes.
            return make(0, flat.distanceTo(0, t), -1, 0L);
        }

        int[] pos = s.pos, end = s.end;
        int depth = 0;
        pos[0] = flat.firstChildOf(0);
        end[0] = pos[0] + flat.childCountOf(0);
        while (pos[depth] < end[depth]) {
            int node = pos[depth]++;
            long nodeDistance = flat.distanceTo(node, t);
            while (flat.childCountOf(node) != 0) {
                if (penultimateDistance <= nodeDistance) break;
                depth++;
                pos[depth] = flat.firstChildOf(node);
                end[depth] = pos[depth] + flat.childCountOf(node);
                node = pos[depth]++;
                nodeDistance = flat.distanceTo(node, t);
            }
            if (flat.childCountOf(node) == 0 && penultimateDistance > nodeDistance) {
                boolean otherBiome = ultimate < 0 || biome[node] != biome[ultimate];
                if (ultimateDistance > nodeDistance) {
                    if (otherBiome) {
                        penultimateDistance = ultimateDistance;
                        penultimate = ultimate;
                    }
                    ultimateDistance = nodeDistance;
                    ultimate = node;
                } else if (otherBiome) {
                    penultimateDistance = nodeDistance;
                    penultimate = node;
                }
            }
            while (depth > 0 && pos[depth] >= end[depth]) depth--;
        }
        s.ultimate = ultimate;
        s.penultimate = penultimate;
        return make(ultimate, ultimateDistance, penultimate, penultimateDistance);
    }

    private Object make(int ultimate, long ultimateDistance, int penultimate, long penultimateDistance) {
        try {
            Object u = ultimate >= 0 ? this.flat.nodeAt(ultimate) : null;
            return penultimate < 0
                    ? one.invokeExact(u, ultimateDistance)
                    : two.invokeExact(u, ultimateDistance, this.flat.nodeAt(penultimate), penultimateDistance);
        } catch (Throwable e) {
            throw new IllegalStateException(e);
        }
    }

    /** Runs Biolith's search and this copy side by side on a fresh thread, so both start with nothing remembered. */
    private boolean matchesBiolith(Object metric, BiFunction<TargetPoint, Object, Object> biolithSearch) throws InterruptedException {
        AtomicReference<Boolean> ok = new AtomicReference<>(Boolean.FALSE);
        Thread check = new Thread(() -> {
            try {
                SplittableRandom random = new SplittableRandom(91217L ^ this.flat.nodeCount());
                long[] p = new long[6];
                for (int n = 0; n < CHECKS; n++) {
                    if (n % 64 == 0) {
                        for (int k = 0; k < 6; k++) p[k] = random.nextLong(-22000L, 22001L);
                    } else {
                        // Mostly small steps, like neighbouring cells of a chunk.
                        for (int k = 0; k < 6; k++) p[k] += random.nextLong(-400L, 401L);
                    }
                    TargetPoint point = new TargetPoint(p[0], p[1], p[2], p[3], p[4], p[5]);
                    Object expected = biolithSearch.apply(point, metric);
                    Object actual = this.search(point);
                    if (!expected.equals(actual)) return;
                }
                ok.set(Boolean.TRUE);
            } catch (Throwable t) {
                LOGGER.debug("Biolith biome search check failed", t);
            }
        }, "CoO Biolith search check");
        check.setDaemon(true);
        check.start();
        check.join();
        return ok.get();
    }
}
