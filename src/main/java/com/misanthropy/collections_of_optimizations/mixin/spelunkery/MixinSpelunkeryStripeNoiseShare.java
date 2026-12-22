package com.misanthropy.collections_of_optimizations.mixin.spelunkery;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SpelunkeryStripeNoise;
import com.ordana.spelunkery.worldgen.feature_configs.BlockStripeFeatureConfig;
import com.ordana.spelunkery.worldgen.feature_configs.util.FastNoiseLite;
import com.ordana.spelunkery.worldgen.features.BlockStripeFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Stone stripes: the warped cellular noise is the same for every stripe feature, so it is computed once per block
 * per chunk and shared (see {@link SpelunkeryStripeNoise}). Also, a feature with a height filter only places stripes
 * near the surface, but it computed the noise for every block of the column before checking the height; blocks the
 * filter rules out now skip straight to the next one. Same stripes.
 */
@Mixin(value = BlockStripeFeature.class, remap = false)
public abstract class MixinSpelunkeryStripeNoiseShare {

    /** Each placement starts with no remembered column height: earlier features may have changed the surface. */
    @org.spongepowered.asm.mixin.injection.Inject(method = "place", at = @At("HEAD"), require = 0)
    private void coo$freshSurface(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir) {
        SpelunkeryStripeNoise.get().forgetSurface();
    }

    /** Height filter first: a block it rules out gets no stripe whatever the noise says. */
    @ModifyExpressionValue(method = "place", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/core/HolderSet;)Z"))
    private boolean coo$heightFilterFirst(boolean isTarget, @Local BlockStripeFeatureConfig config,
                                          @Local(ordinal = 1) BlockPos pos, @Local ChunkAccess chunk) {
        if (!isTarget || !CoOConfig.spelunkeryShareStripeNoise || !config.useHeightFilter) {
            return isTarget;
        }
        return pos.getY() > SpelunkeryStripeNoise.get().surface(chunk, pos.getX(), pos.getZ()) - config.bottomOffset;
    }

    @Redirect(method = "place", require = 0, at = @At(value = "INVOKE",
            target = "Lcom/ordana/spelunkery/worldgen/feature_configs/util/FastNoiseLite;DomainWarp(Lcom/ordana/spelunkery/worldgen/feature_configs/util/FastNoiseLite$Vector3;)V"))
    private void coo$sharedWarp(FastNoiseLite warp, FastNoiseLite.Vector3 vec,
                                @Local(ordinal = 0) FastNoiseLite cellNoise, @Local(ordinal = 1) FastNoiseLite bufferNoise,
                                @Local ChunkAccess chunk) {
        SpelunkeryStripeNoise cache = SpelunkeryStripeNoise.get();
        cache.current = -1;
        if (!CoOConfig.spelunkeryShareStripeNoise) {
            warp.DomainWarp(vec);
            return;
        }
        int x = (int) vec.x, y = (int) vec.y, z = (int) vec.z;
        int slot = cache.slot(x, y, z, chunk.getMinBuildHeight(), chunk.getHeight());
        if (slot >= 0 && cache.has(slot)) {
            cache.currentCell = cache.cell(slot);
            cache.currentBuffer = cache.buffer(slot);
            cache.current = slot;
            return;
        }
        warp.DomainWarp(vec);
        float cellValue = cellNoise.GetNoise(vec.x, vec.y, vec.z);
        float bufferValue = bufferNoise.GetNoise(vec.x, vec.y, vec.z);
        if (slot >= 0) {
            cache.put(slot, cellValue, bufferValue);
        }
        cache.currentCell = cellValue;
        cache.currentBuffer = bufferValue;
        cache.current = Integer.MAX_VALUE;
    }

    @Redirect(method = "place", require = 0, at = @At(value = "INVOKE", ordinal = 0,
            target = "Lcom/ordana/spelunkery/worldgen/feature_configs/util/FastNoiseLite;GetNoise(DDD)F"))
    private float coo$sharedCell(FastNoiseLite noise, double x, double y, double z) {
        SpelunkeryStripeNoise cache = SpelunkeryStripeNoise.get();
        return cache.current != -1 ? cache.currentCell : noise.GetNoise(x, y, z);
    }

    @Redirect(method = "place", require = 0, at = @At(value = "INVOKE", ordinal = 1,
            target = "Lcom/ordana/spelunkery/worldgen/feature_configs/util/FastNoiseLite;GetNoise(DDD)F"))
    private float coo$sharedBuffer(FastNoiseLite noise, double x, double y, double z) {
        SpelunkeryStripeNoise cache = SpelunkeryStripeNoise.get();
        return cache.current != -1 ? cache.currentBuffer : noise.GetNoise(x, y, z);
    }
}
