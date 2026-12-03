package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.github.alexthe666.citadel.animation.AnimationHandler;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Citadel sends every mob animation to every player on the server. Send it only to the players that track the
 * mob; anyone else had nothing to apply it to. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = AnimationHandler.class, remap = false)
public abstract class MixinCitadelTrackedBroadcast {

    @WrapOperation(method = "sendAnimationMessage", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/neoforged/neoforge/network/PacketDistributor;sendToAllPlayers(Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;[Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;)V"))
    private void coo$trackingOnly(CustomPacketPayload payload, CustomPacketPayload[] more, Operation<Void> original,
                                  @Local(argsOnly = true) Entity entity) {
        if (CoOConfig.citadelTrackingOnlyBroadcast && entity != null && !entity.level().isClientSide) {
            PacketDistributor.sendToPlayersTrackingEntity(entity, payload, more);
            return;
        }
        original.call(payload, more);
    }
}
