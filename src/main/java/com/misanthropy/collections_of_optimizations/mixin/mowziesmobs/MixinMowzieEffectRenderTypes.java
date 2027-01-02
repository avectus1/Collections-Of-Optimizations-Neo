package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.client.render.MMRenderType;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mowzie builds a brand new glow or solar flare render type (state shards, name, buffer settings) every time a glowing
 * effect is drawn, every frame. Render types are immutable; keep one per texture. Render thread only.
 */
@Mixin(value = MMRenderType.class, remap = false)
public abstract class MixinMowzieEffectRenderTypes {
    @Unique
    private static final Map<ResourceLocation, RenderType> COO$GLOW = new HashMap<>();
    @Unique
    private static final Map<ResourceLocation, RenderType> COO$FLARE = new HashMap<>();

    @Inject(method = "getGlowingEffect", at = @At("HEAD"), cancellable = true)
    private static void coo$cachedGlow(ResourceLocation texture, CallbackInfoReturnable<RenderType> cir) {
        if (CoOConfig.mowziesmobsCacheEffectRenderTypes) {
            RenderType cached = COO$GLOW.get(texture);
            if (cached != null) {
                cir.setReturnValue(cached);
            }
        }
    }

    @Inject(method = "getGlowingEffect", at = @At("RETURN"))
    private static void coo$keepGlow(ResourceLocation texture, CallbackInfoReturnable<RenderType> cir) {
        if (CoOConfig.mowziesmobsCacheEffectRenderTypes && texture != null && cir.getReturnValue() != null) {
            COO$GLOW.putIfAbsent(texture, cir.getReturnValue());
        }
    }

    @Inject(method = "getSolarFlare", at = @At("HEAD"), cancellable = true)
    private static void coo$cachedFlare(ResourceLocation texture, CallbackInfoReturnable<RenderType> cir) {
        if (CoOConfig.mowziesmobsCacheEffectRenderTypes) {
            RenderType cached = COO$FLARE.get(texture);
            if (cached != null) {
                cir.setReturnValue(cached);
            }
        }
    }

    @Inject(method = "getSolarFlare", at = @At("RETURN"))
    private static void coo$keepFlare(ResourceLocation texture, CallbackInfoReturnable<RenderType> cir) {
        if (CoOConfig.mowziesmobsCacheEffectRenderTypes && texture != null && cir.getReturnValue() != null) {
            COO$FLARE.putIfAbsent(texture, cir.getReturnValue());
        }
    }
}
