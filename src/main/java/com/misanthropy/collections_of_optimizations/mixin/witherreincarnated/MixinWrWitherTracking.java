package com.misanthropy.collections_of_optimizations.mixin.witherreincarnated;

import com.misanthropy.collections_of_optimizations.core.WrState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Counts Withers as they enter and leave a level, see {@link WrState}. Ported from Collections of Optimizations 6.0.12. */
@Mixin(value = Entity.class, remap = false)
public abstract class MixinWrWitherTracking {

    @Inject(method = "onAddedToLevel", at = @At("HEAD"), require = 0)
    private void coo$witherAdded(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (self instanceof WitherBoss && !self.isAddedToLevel()) {
            WrState.added(self.level().isClientSide);
        }
    }

    @Inject(method = "onRemovedFromLevel", at = @At("HEAD"), require = 0)
    private void coo$witherRemoved(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (self instanceof WitherBoss && self.isAddedToLevel()) {
            WrState.removed(self.level().isClientSide);
        }
    }
}
