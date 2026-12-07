package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.core.OutlineOverlaySkip;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Vanilla copies the glowing outline target over the whole screen every frame, even when nothing is glowing and
 * the target is empty. Only the copy is skipped, so anything else hooked into doEntityOutline still runs.
 */
@Mixin(value = LevelRenderer.class, remap = false)
public abstract class MixinLevelRendererOutlineSkip {
    @WrapOperation(method = "doEntityOutline",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen(IIZ)V"),
            require = 0)
    private void coo$skipEmptyOutline(RenderTarget target, int width, int height, boolean disableBlend, Operation<Void> original) {
        if (!OutlineOverlaySkip.skipCopy()) {
            original.call(target, width, height, disableBlend);
        }
    }
}
