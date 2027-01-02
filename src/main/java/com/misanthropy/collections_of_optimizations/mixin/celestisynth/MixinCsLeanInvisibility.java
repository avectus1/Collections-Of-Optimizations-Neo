package com.misanthropy.collections_of_optimizations.mixin.celestisynth;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.thecelestialworkshop.celestisynth.common.capabilities.CSEntityCapabilityProvider;

/**
 * Celestisynth answers isInvisible (asked many times per entity per frame, and on the server) through an Optional, an
 * AtomicBoolean and a lambda, and its getData creates its data on every living entity that is asked. An entity without
 * that data has no true invisibility (new data starts at 0), so only read it when it is there. Same answers.
 */
@Mixin(value = Entity.class, priority = 1500)
public abstract class MixinCsLeanInvisibility {
    @TargetHandler(mixin = "org.thecelestialworkshop.celestisynth.mixin.EntityMixin", name = "isInvisible")
    @WrapMethod(method = "@MixinSquared:Handler", require = 0)
    private void coo$leanInvisible(CallbackInfoReturnable<Boolean> cir, Operation<Void> original) {
        if (!CoOConfig.celestisynthLeanInvisibility) {
            original.call(cir);
            return;
        }
        if ((Object) this instanceof LivingEntity living && living.hasData(CSEntityCapabilityProvider.CAPABILITY)
                && living.getData(CSEntityCapabilityProvider.CAPABILITY).getTrueInvisibility() > 0) {
            cir.setReturnValue(true);
        }
    }

    @TargetHandler(mixin = "org.thecelestialworkshop.celestisynth.mixin.EntityMixin", name = "isInvisibleTo")
    @WrapMethod(method = "@MixinSquared:Handler", require = 0)
    private void coo$leanInvisibleTo(net.minecraft.world.entity.player.Player viewer, CallbackInfoReturnable<Boolean> cir, Operation<Void> original) {
        if (!CoOConfig.celestisynthLeanInvisibility) {
            original.call(viewer, cir);
            return;
        }
        if ((Object) this instanceof LivingEntity living && living.hasData(CSEntityCapabilityProvider.CAPABILITY)
                && living.getData(CSEntityCapabilityProvider.CAPABILITY).getTrueInvisibility() > 0) {
            cir.setReturnValue(true);
        }
    }
}
