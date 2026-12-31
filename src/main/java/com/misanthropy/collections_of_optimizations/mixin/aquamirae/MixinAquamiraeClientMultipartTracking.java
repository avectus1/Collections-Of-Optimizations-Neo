package com.misanthropy.collections_of_optimizations.mixin.aquamirae;

import com.misanthropy.collections_of_optimizations.core.AquamiraeMultipartCount;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Counts Aquamirae multipart entities as the level starts and stops tracking them, see {@link AquamiraeMultipartCount}. */
@Mixin(targets = "net.minecraft.client.multiplayer.ClientLevel$EntityCallbacks")
public abstract class MixinAquamiraeClientMultipartTracking {
    @Inject(method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private void coo$tracked(Entity entity, CallbackInfo ci) {
        AquamiraeMultipartCount.tracked(entity);
    }

    @Inject(method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private void coo$untracked(Entity entity, CallbackInfo ci) {
        AquamiraeMultipartCount.untracked(entity);
    }
}
