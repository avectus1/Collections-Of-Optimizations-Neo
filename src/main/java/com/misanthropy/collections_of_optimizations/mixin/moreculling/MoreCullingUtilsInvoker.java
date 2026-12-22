package com.misanthropy.collections_of_optimizations.mixin.moreculling;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "ca.fxco.moreculling.utils.CullingUtils", remap = false)
public interface MoreCullingUtilsInvoker {
    @Invoker(value = "shouldDrawFace", remap = false)
    static boolean coo$shouldDrawFace(BlockGetter world, BlockState thisState, BlockState sideState, BlockPos thisPos, BlockPos sidePos, Direction side) {
        throw new AssertionError();
    }
}
