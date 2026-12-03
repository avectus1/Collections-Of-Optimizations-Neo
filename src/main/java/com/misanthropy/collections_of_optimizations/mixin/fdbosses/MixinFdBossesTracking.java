package com.misanthropy.collections_of_optimizations.mixin.fdbosses;

import com.misanthropy.collections_of_optimizations.core.FdBossesPresence;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Counts Qliphoth Awakening boss spawners and kinetic fields entering and leaving a level, see {@link FdBossesPresence}. */
@Mixin(value = Entity.class, remap = false)
public abstract class MixinFdBossesTracking {

    @Inject(method = "onAddedToLevel", at = @At("HEAD"), require = 0)
    private void coo$fdBossesAdded(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (!self.isAddedToLevel()) {
            FdBossesPresence.added(self, self.level().isClientSide);
        }
    }

    @Inject(method = "onRemovedFromLevel", at = @At("HEAD"), require = 0)
    private void coo$fdBossesRemoved(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (self.isAddedToLevel()) {
            FdBossesPresence.removed(self, self.level().isClientSide);
        }
    }
}
