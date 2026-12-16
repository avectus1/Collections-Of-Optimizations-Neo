package com.misanthropy.collections_of_optimizations.mixin.spelunkery;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SpelunkeryStripeMemo;
import com.ordana.spelunkery.worldgen.features.BlockStripeFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Stone stripes walk every block from the bottom of the world up to the surface of each column, and for each one they
 * ask whether its biome is in the feature's biome list and whether the block is in one or two block tags. Underground
 * almost every block in a row is the same stone and the biome only changes every few blocks, so remember the last
 * answer for each question within one placement and give it again while the biome or block is the same object.
 * The biome itself is also read once per 4x4x4 biome cell instead of once per block (the walk goes up a column,
 * so four blocks in a row share a cell). Same answers, so the same stripes.
 */
@Mixin(value = BlockStripeFeature.class, remap = false)
public abstract class MixinSpelunkeryStripeLookups {
    @Unique
    private static SpelunkeryStripeMemo coo$memo(LocalRef<SpelunkeryStripeMemo> ref) {
        SpelunkeryStripeMemo memo = ref.get();
        if (memo == null) {
            memo = new SpelunkeryStripeMemo();
            ref.set(memo);
        }
        return memo;
    }

    @WrapOperation(method = "place",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/HolderSet;contains(Lnet/minecraft/core/Holder;)Z"),
            require = 0)
    private boolean coo$biomeMemo(HolderSet<?> set, Holder<?> biome, Operation<Boolean> original,
                                  @Share("coo$stripeMemo") LocalRef<SpelunkeryStripeMemo> ref) {
        if (!CoOConfig.spelunkeryStripeLookupMemo) {
            return original.call(set, biome);
        }
        SpelunkeryStripeMemo memo = coo$memo(ref);
        if (memo.biome != biome) {
            memo.biomeIn = original.call(set, biome);
            memo.biome = biome;
        }
        return memo.biomeIn;
    }

    @WrapOperation(method = "place",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/core/HolderSet;)Z"),
            require = 0)
    private boolean coo$tagMemo(BlockState state, HolderSet<Block> set, Operation<Boolean> original,
                                @Share("coo$stripeMemo") LocalRef<SpelunkeryStripeMemo> ref) {
        if (!CoOConfig.spelunkeryStripeLookupMemo) {
            return original.call(state, set);
        }
        SpelunkeryStripeMemo memo = coo$memo(ref);
        if (memo.setA == null || memo.setA == set) {
            if (memo.setA != set || memo.stateA != state) {
                memo.inA = original.call(state, set);
                memo.setA = set;
                memo.stateA = state;
            }
            return memo.inA;
        }
        if (memo.setB != set || memo.stateB != state) {
            memo.inB = original.call(state, set);
            memo.setB = set;
            memo.stateB = state;
        }
        return memo.inB;
    }

    @WrapOperation(method = "place",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/ChunkAccess;getNoiseBiome(III)Lnet/minecraft/core/Holder;"),
            require = 0)
    @SuppressWarnings("unchecked")
    private Holder<?> coo$quartBiome(ChunkAccess chunk, int x, int y, int z, Operation<Holder<?>> original,
                                     @Share("coo$stripeMemo") LocalRef<SpelunkeryStripeMemo> ref) {
        if (!CoOConfig.spelunkeryStripeQuartBiome) {
            return original.call(chunk, x, y, z);
        }
        SpelunkeryStripeMemo memo = coo$memo(ref);
        if (memo.quartBiome == null || memo.quartChunk != chunk || memo.quartX != x || memo.quartY != y || memo.quartZ != z) {
            memo.quartBiome = original.call(chunk, x, y, z);
            memo.quartChunk = chunk;
            memo.quartX = x;
            memo.quartY = y;
            memo.quartZ = z;
        }
        return (Holder<?>) memo.quartBiome;
    }
}
