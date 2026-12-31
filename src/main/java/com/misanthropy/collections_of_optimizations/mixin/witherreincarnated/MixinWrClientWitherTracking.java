package com.misanthropy.collections_of_optimizations.mixin.witherreincarnated;

import com.misanthropy.collections_of_optimizations.core.WrState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Counts Withers as the client level starts and stops tracking them, see {@link WrState}. Tracking start and end always
 * come in pairs (NeoForge's added/removed hooks don't: an entity whose chunk drops out of range and comes back is
 * removed once and not added again).
 */
@Mixin(targets = "net.minecraft.client.multiplayer.ClientLevel$EntityCallbacks")
public abstract class MixinWrClientWitherTracking {
    @Inject(method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private void coo$witherTracked(Entity entity, CallbackInfo ci) {
        if (entity instanceof WitherBoss) {
            WrState.added(true);
        }
    }

    @Inject(method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private void coo$witherUntracked(Entity entity, CallbackInfo ci) {
        if (entity instanceof WitherBoss) {
            WrState.removed(true);
        }
    }
}
