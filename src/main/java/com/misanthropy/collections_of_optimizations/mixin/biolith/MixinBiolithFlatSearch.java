package com.misanthropy.collections_of_optimizations.mixin.biolith;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.BiolithFlatHolder;
import com.misanthropy.collections_of_optimizations.core.BiolithFlatSearch;
import com.terraformersmc.biolith.api.biome.BiolithFittestNodes;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Biolith's overworld and nether biome lookups go through CoO's flat copy of Biolith's two-best search. */
@Pseudo
@Mixin(targets = "com.terraformersmc.biolith.impl.compat.VanillaCompat", remap = false)
public abstract class MixinBiolithFlatSearch {
    @Redirect(method = {"getBiome", "getEndBiome"}, require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/biome/Climate$RTree;biolith$searchTreeGet(Lnet/minecraft/world/level/biome/Climate$TargetPoint;Lnet/minecraft/world/level/biome/Climate$DistanceMetric;)Lcom/terraformersmc/biolith/api/biome/BiolithFittestNodes;"))
    private static BiolithFittestNodes<?> coo$flatSearch(@Coerce Object tree, Climate.TargetPoint point, @Coerce Object metric) {
        if (CoOConfig.biolithFlatSearch) {
            BiolithFlatSearch flat = ((BiolithFlatHolder) tree).coo$biolithFlat(metric);
            if (flat.usable()) {
                BiolithFittestNodes<?> found = (BiolithFittestNodes<?>) flat.search(point);
                if (COO_VERIFY) coo$verify(found, coo$biolith(tree, point, metric));
                return found;
            }
        }
        return coo$biolith(tree, point, metric);
    }

    @Unique
    private static volatile java.lang.reflect.Method coo$biolithSearch;
    @Unique
    private static final boolean COO_VERIFY = System.getenv("COO_VERIFY_BIOLITH") != null;
    @Unique
    private static final java.util.concurrent.atomic.AtomicLong COO_CHECKED = new java.util.concurrent.atomic.AtomicLong();
    @Unique
    private static final java.util.concurrent.atomic.AtomicLong COO_WRONG = new java.util.concurrent.atomic.AtomicLong();

    /** Test builds only (COO_VERIFY_BIOLITH set): compare every lookup with Biolith's own answer. */
    @Unique
    private static void coo$verify(Object ours, Object biolith) {
        long wrong = ours.equals(biolith) ? COO_WRONG.get() : COO_WRONG.incrementAndGet();
        long n = COO_CHECKED.incrementAndGet();
        if (n % 200000 == 0) org.apache.logging.log4j.LogManager.getLogger("collections_of_optimizations").info("Biolith search check: {} lookups, {} different", n, wrong);
    }

    @Unique
    private static BiolithFittestNodes<?> coo$biolith(Object tree, Climate.TargetPoint point, Object metric) {
        try {
            java.lang.reflect.Method search = coo$biolithSearch;
            if (search == null) {
                for (java.lang.reflect.Method m : tree.getClass().getMethods()) {
                    if (m.getName().equals("biolith$searchTreeGet") && m.getParameterCount() == 2) search = m;
                }
                if (search == null) throw new IllegalStateException("Biolith search is missing");
                coo$biolithSearch = search;
            }
            return (BiolithFittestNodes<?>) search.invoke(tree, point, metric);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
