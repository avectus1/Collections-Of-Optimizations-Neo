package com.misanthropy.collections_of_optimizations.mixin.moreculling;

import com.misanthropy.collections_of_optimizations.core.MoreCullingCantCull;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A world renderer reload (graphics or More Culling settings changed) makes the stored culling answers stale. */
@Mixin(LevelRenderer.class)
public abstract class MixinLevelRendererCantCullReset {

    @Inject(method = "allChanged", at = @At("HEAD"))
    private void coo$resetCantCull(CallbackInfo ci) {
        MoreCullingCantCull.bump();
    }
}
