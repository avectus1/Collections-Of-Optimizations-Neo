package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.Options;
import net.neoforged.fml.ModLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * When mod loading fails the game still saves options.txt on its way to the error screen, and since the broken
 * mods never registered their key binds, their keys are written out as missing and lost. Don't save in that case.
 */
@Mixin(value = Options.class, remap = false)
public abstract class MixinOptionsSaveGuard {
    @Inject(method = "save", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$keepOptionsOnLoadError(CallbackInfo ci) {
        if (CoOConfig.vanillaKeepOptionsOnLoadError && ModLoader.hasErrors()) {
            ci.cancel();
        }
    }
}
