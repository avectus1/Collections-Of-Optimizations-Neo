package com.misanthropy.collections_of_optimizations.mixin.iris;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import de.odysseus.ithaka.digraph.Digraph;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

/**
 * Iris sorts the translucent entity render types every frame: it builds a graph of which type was drawn after
 * which, removes a minimum feedback arc set and sorts it. The graph is almost always the same as last frame, so
 * keep a flat record of it (vertices, edges and weights, in iteration order) and reuse the last order while it
 * matches. The arc set search is seeded with a fixed value, so the same graph always gives the same order.
 */
@Pseudo
@Mixin(targets = "net.irisshaders.batchedentityrendering.impl.ordering.GraphTranslucencyRenderOrderManager", remap = false)
public abstract class MixinGraphTranslucencyOrderCache {

    @Shadow @Final private EnumMap<?, ?> types;

    @Unique private ArrayList<Object> coo$lastKeys = new ArrayList<>();
    @Unique private IntArrayList coo$lastInts = new IntArrayList();
    @Unique private ArrayList<Object> coo$keys = new ArrayList<>();
    @Unique private IntArrayList coo$ints = new IntArrayList();
    @Unique private List<?> coo$lastOrder;

    @WrapMethod(method = "getRenderOrder")
    private List<?> coo$reuseOrder(Operation<List<?>> original) {
        if (!CoOConfig.irisCacheTranslucencyOrder) {
            coo$lastOrder = null;
            return original.call();
        }
        ArrayList<Object> keys = coo$keys;
        IntArrayList ints = coo$ints;
        keys.clear();
        ints.clear();
        for (Object value : types.values()) {
            @SuppressWarnings("unchecked")
            Digraph<Object> graph = (Digraph<Object>) value;
            ints.add(-1);
            for (Object vertex : graph.vertices()) {
                keys.add(vertex);
                ints.add(-2);
                for (Object target : graph.targets(vertex)) {
                    keys.add(target);
                    ints.add(graph.get(vertex, target).orElse(0));
                }
            }
        }
        List<?> last = coo$lastOrder;
        if (last != null && ints.equals(coo$lastInts) && coo$sameKeys(keys, coo$lastKeys)) {
            return new ArrayList<>(last);
        }
        List<?> order = original.call();
        coo$lastOrder = new ArrayList<>(order);
        coo$keys = coo$lastKeys;
        coo$ints = coo$lastInts;
        coo$lastKeys = keys;
        coo$lastInts = ints;
        return order;
    }

    @Unique
    private static boolean coo$sameKeys(ArrayList<Object> a, ArrayList<Object> b) {
        int n = a.size();
        if (n != b.size()) {
            return false;
        }
        for (int i = 0; i < n; i++) {
            if (a.get(i) != b.get(i)) {
                return false;
            }
        }
        return true;
    }
}
