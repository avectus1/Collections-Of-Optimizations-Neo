package com.misanthropy.collections_of_optimizations.mixin.fdbosses;

import com.misanthropy.collections_of_optimizations.core.FdBossesPresence;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Counts boss spawners and kinetic fields as the server level starts and stops tracking them, see {@link FdBossesPresence}. */
@Mixin(targets = "net.minecraft.server.level.ServerLevel$EntityCallbacks")
public abstract class MixinFdBossesServerTracking {
    @Inject(method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private void coo$tracked(Entity entity, CallbackInfo ci) {
        FdBossesPresence.added(entity, false);
    }

    @Inject(method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private void coo$untracked(Entity entity, CallbackInfo ci) {
        FdBossesPresence.removed(entity, false);
    }
}
