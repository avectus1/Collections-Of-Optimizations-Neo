package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.sugar.Local;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

/**
 * Trees with a canopy wider than the leaf range (Bigger Vanilla Trees' acacia, for example) leave leaves more
 * than 6 blocks from any log. They decay right after the tree generates. Remove them when the tree is placed.
 */
@Mixin(value = TreeFeature.class, remap = false)
public abstract class MixinTreeFeatureTrimLeaves {

    @Inject(method = "place", at = @At("RETURN"))
    private void coo$trimUnreachableLeaves(FeaturePlaceContext<TreeConfiguration> context, CallbackInfoReturnable<Boolean> cir,
                                           @Local(ordinal = 2) Set<BlockPos> foliage) {
        if (!CoOConfig.vanillaTrimUnreachableLeaves || !cir.getReturnValue()) {
            return;
        }
        WorldGenLevel level = context.level();
        for (BlockPos pos : foliage) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof LeavesBlock
                    && !state.getValue(LeavesBlock.PERSISTENT)
                    && state.getValue(LeavesBlock.DISTANCE) >= LeavesBlock.DECAY_DISTANCE) {
                BlockState replacement = state.getValue(LeavesBlock.WATERLOGGED) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
                level.setBlock(pos, replacement, 19);
            }
        }
    }
}
