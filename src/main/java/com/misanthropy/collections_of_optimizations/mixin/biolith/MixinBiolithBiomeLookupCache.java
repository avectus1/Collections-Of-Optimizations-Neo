package com.misanthropy.collections_of_optimizations.mixin.biolith;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.BiomeLookupCache;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * The biome lookup cache, for when Biolith is installed. Biolith answers every overworld lookup from its own
 * HEAD inject and returns early, so the plain HEAD/RETURN cache never sees a single lookup. Wrapping the whole
 * method puts the cache outside Biolith's inject: a remembered position skips Biolith's climate sample and
 * tree search, and a new one stores whatever Biolith answered.
 */
@Mixin(value = MultiNoiseBiomeSource.class, remap = false)
public abstract class MixinBiolithBiomeLookupCache {
    @Unique
    private volatile BiomeLookupCache coo$biolithLookups;

    @Unique
    private BiomeLookupCache coo$biolithCache() {
        BiomeLookupCache cache = this.coo$biolithLookups;
        if (cache == null) {
            synchronized (this) {
                cache = this.coo$biolithLookups;
                if (cache == null) {
                    cache = new BiomeLookupCache();
                    this.coo$biolithLookups = cache;
                }
            }
        }
        return cache;
    }

    @WrapMethod(method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;")
    private Holder<Biome> coo$cachedBiolithLookup(int x, int y, int z, Climate.Sampler sampler, Operation<Holder<Biome>> original) {
        if (!CoOConfig.vanillaCacheBiomeLookups || sampler == null || !BiomeLookupCache.cacheable(x, y, z)) {
            return original.call(x, y, z, sampler);
        }
        BiomeLookupCache cache = this.coo$biolithCache();
        Holder<Biome> known = cache.get(sampler, x, y, z);
        if (known != null) return known;
        Holder<Biome> value = original.call(x, y, z, sampler);
        if (value != null) cache.put(sampler, x, y, z, value);
        return value;
    }
}
