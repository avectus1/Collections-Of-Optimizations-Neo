package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Optional: boss bars that ask for world fog (the Ender Dragon's) no longer thicken the fog. */
@Mixin(BossHealthOverlay.class)
public abstract class MixinBossOverlayNoFog {

    @Inject(method = "shouldCreateWorldFog", at = @At("HEAD"), cancellable = true)
    private void coo$noBossFog(CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.vanillaNoBossFog) {
            cir.setReturnValue(false);
        }
    }
}
