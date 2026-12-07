package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.OutlineOverlaySkip;
import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderTarget.class, remap = false)
public abstract class MixinRenderTargetOutlineWatch {
    @Shadow
    @Final
    private float[] clearChannels;

    @Inject(method = "clear", at = @At("HEAD"), require = 0)
    private void coo$outlineClearStart(boolean clearError, CallbackInfo ci) {
        OutlineOverlaySkip.clearStart((RenderTarget) (Object) this);
    }

    @Inject(method = "clear", at = @At("RETURN"), require = 0)
    private void coo$outlineClearEnd(boolean clearError, CallbackInfo ci) {
        OutlineOverlaySkip.clearEnd((RenderTarget) (Object) this, this.clearChannels[3]);
    }

    @Inject(method = "_bindWrite", at = @At("HEAD"), require = 0)
    private void coo$outlineDrawnInto(boolean setViewport, CallbackInfo ci) {
        OutlineOverlaySkip.boundForWrite((RenderTarget) (Object) this);
    }
}
