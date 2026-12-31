package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.client.model.entity.ModelElokosa;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The Elokosa model runs all seven of its walk and run cycles every frame and blends them by weight; every bone
 * change in them is "add weight times something", so a cycle with weight zero moves nothing. Skip those. The
 * backward walk also shows both arms, which is kept.
 */
@Mixin(value = ModelElokosa.class, remap = false)
public abstract class MixinMowzieElokosaMotion {
    @Inject(method = {"walkForwardAnim(DFFF)V", "walkLeftAnim(DFFF)V", "walkRightAnim(DFFF)V", "runAnim(DFFF)V", "walkAnimDay(DFFF)V", "runAnimDay(DFFF)V"}, at = @At("HEAD"), cancellable = true)
    private void coo$skipWeightless(double blend, float limbSwing, float limbSwingAmount, float speed, CallbackInfo ci) {
        if (blend == 0.0 && CoOConfig.mowziesmobsSkipWeightlessCycles) {
            ci.cancel();
        }
    }

    @Inject(method = "walkBackwardAnim(DFFF)V", at = @At("HEAD"), cancellable = true)
    private void coo$skipWeightlessBackward(double blend, float limbSwing, float limbSwingAmount, float speed, CallbackInfo ci) {
        if (blend == 0.0 && CoOConfig.mowziesmobsSkipWeightlessCycles) {
            ModelElokosa model = (ModelElokosa) (Object) this;
            model.getMowzieBone("leftArm").setHidden(false);
            model.getMowzieBone("rightArm").setHidden(false);
            ci.cancel();
        }
    }
}
