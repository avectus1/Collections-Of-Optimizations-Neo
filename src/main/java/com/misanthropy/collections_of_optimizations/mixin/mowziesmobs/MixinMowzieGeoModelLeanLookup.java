package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.client.model.tools.geckolib.MowzieGeoBone;
import com.bobmowzie.mowziesmobs.client.model.tools.geckolib.MowzieGeoModel;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import software.bernie.geckolib.cache.object.GeoBone;

/**
 * Mowzie's models look bones and animation controllers up by name many times per frame, each time through
 * GeckoLib's Optional-returning getBone. Ask the animation processor directly: the same bone, no Optional.
 */
@Mixin(value = MowzieGeoModel.class, remap = false)
public abstract class MixinMowzieGeoModelLeanLookup {
    @Inject(method = "getMowzieBone", at = @At("HEAD"), cancellable = true)
    private void coo$bone(String name, CallbackInfoReturnable<MowzieGeoBone> cir) {
        if (CoOConfig.mowziesmobsLeanBoneLookup) {
            cir.setReturnValue((MowzieGeoBone) ((MowzieGeoModel<?>) (Object) this).getAnimationProcessor().getBone(name));
        }
    }

    @Inject(method = "getControllerValue", at = @At("HEAD"), cancellable = true)
    private void coo$controller(String name, CallbackInfoReturnable<Float> cir) {
        if (CoOConfig.mowziesmobsLeanBoneLookup) {
            MowzieGeoModel<?> self = (MowzieGeoModel<?>) (Object) this;
            if (!self.isInitialized()) {
                cir.setReturnValue(0.0F);
            } else {
                GeoBone bone = self.getAnimationProcessor().getBone(name);
                cir.setReturnValue(bone == null ? 0.0F : bone.getPosX());
            }
        }
    }

    @Inject(method = "getControllerValueInverted", at = @At("HEAD"), cancellable = true)
    private void coo$controllerInverted(String name, CallbackInfoReturnable<Float> cir) {
        if (CoOConfig.mowziesmobsLeanBoneLookup) {
            MowzieGeoModel<?> self = (MowzieGeoModel<?>) (Object) this;
            if (!self.isInitialized()) {
                cir.setReturnValue(1.0F);
            } else {
                GeoBone bone = self.getAnimationProcessor().getBone(name);
                cir.setReturnValue(bone == null ? 1.0F : 1.0F - bone.getPosX());
            }
        }
    }
}
