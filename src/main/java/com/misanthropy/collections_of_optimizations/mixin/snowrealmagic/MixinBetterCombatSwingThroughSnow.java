package com.misanthropy.collections_of_optimizations.mixin.snowrealmagic;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SnowRealMagicCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Better Combat lets you swing through grass and other plants, but Snow! Real Magic! turns snowy plants into its
 * own snow-covered block, so the swing stopped at them as if they were solid. Show Better Combat the plant inside
 * the snow, unless the snow itself is (nearly) a full block. Ported from Fyoncle's "Snow Real Magic - Better
 * Combat Compat" (MIT, Fabric). Must apply after Better Combat's own Minecraft mixin, which adds the method.
 */
@Mixin(value = Minecraft.class, priority = 1500, remap = false)
public abstract class MixinBetterCombatSwingThroughSnow {
    @WrapOperation(
            method = "isTargetingMineableBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"),
            require = 0
    )
    private BlockState coo$seeThroughSnowloggedPlants(ClientLevel level, BlockPos pos, Operation<BlockState> original) {
        BlockState state = original.call(level, pos);
        if (!CoOConfig.snowRealMagicBetterCombatSwingThrough) {
            return state;
        }
        boolean nearlyFullSnow = SnowRealMagicCompat.layers(state, level, pos) >= 8
                || (state.hasProperty(SnowLayerBlock.LAYERS) && state.getValue(SnowLayerBlock.LAYERS) >= 6);
        return nearlyFullSnow ? state : SnowRealMagicCompat.unwrap(state, level, pos);
    }
}
