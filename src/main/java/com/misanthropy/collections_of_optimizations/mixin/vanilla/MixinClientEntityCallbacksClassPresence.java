package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Client side of the per-class entity counts: the entities the client level's searches can see. */
@Mixin(targets = "net.minecraft.client.multiplayer.ClientLevel$EntityCallbacks")
public abstract class MixinClientEntityCallbacksClassPresence {
    @Shadow
    @Final
    ClientLevel this$0;

    @Inject(method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private void coo$tracked(Entity entity, CallbackInfo ci) {
        ((ClassPresence.Holder) this.this$0).coo$classPresence().added(entity.getClass());
    }

    @Inject(method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private void coo$untracked(Entity entity, CallbackInfo ci) {
        ((ClassPresence.Holder) this.this$0).coo$classPresence().removed(entity.getClass());
    }
}
