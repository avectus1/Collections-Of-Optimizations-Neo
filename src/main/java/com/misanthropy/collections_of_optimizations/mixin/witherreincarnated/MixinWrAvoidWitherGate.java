package com.misanthropy.collections_of_optimizations.mixin.witherreincarnated;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.WrState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Wither Reincarnated gives mobs a goal to flee from Withers that searches a box around the mob for one on every goal
 * check. With no Wither loaded on the server it can only find nothing. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(targets = "com.alexander.witherreincarnated.events.ModifyAIEvent$5", remap = false)
public abstract class MixinWrAvoidWitherGate {

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$noWitherNoScan(CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.witherreincarnatedSkipIdleWitherScans && !WrState.anyOnServer()) {
            cir.setReturnValue(false);
        }
    }
}
