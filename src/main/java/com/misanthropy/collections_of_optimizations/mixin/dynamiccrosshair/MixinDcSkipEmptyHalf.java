package com.misanthropy.collections_of_optimizations.mixin.dynamiccrosshair;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.blaze3d.systems.RenderSystem;
import mod.crend.dynamiccrosshair.component.CrosshairComponent;
import mod.crend.dynamiccrosshair.component.CrosshairHandler;
import mod.crend.dynamiccrosshair.render.CrosshairRenderer;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Dynamic Crosshair draws the crosshair in two halves (inverted colors, then plain), and each half clears a whole
 * screen-sized framebuffer and draws it back over the screen, every frame. Most crosshairs have nothing in the plain
 * half; drawing an empty framebuffer with normal blending changes nothing, so skip that half and only leave the blend
 * state as it would have been.
 */
@Mixin(value = CrosshairRenderer.class, remap = false)
public abstract class MixinDcSkipEmptyHalf {
    @Unique
    private static boolean coo$plainHalfEmpty() {
        if (!CoOConfig.dynamiccrosshairSkipEmptyHalf) {
            return false;
        }
        CrosshairComponent crosshair = CrosshairHandler.getActiveCrosshair();
        return crosshair != null && crosshair.getStylesWithoutBlend().isEmpty();
    }

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lmod/crend/dynamiccrosshair/render/CrosshairRenderer;preRenderHalf()V", ordinal = 1), require = 0)
    private static void coo$skipPre(Operation<Void> original) {
        if (!coo$plainHalfEmpty()) {
            original.call();
        }
    }

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lmod/crend/dynamiccrosshair/render/CrosshairRenderer;postRenderHalf(Lnet/minecraft/client/gui/GuiGraphics;Z)V", ordinal = 1), require = 0)
    private static void coo$skipPost(GuiGraphics context, boolean blend, Operation<Void> original) {
        if (coo$plainHalfEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            return;
        }
        original.call(context, blend);
    }
}
