package com.misanthropy.collections_of_optimizations.mixin.cognition;

import com.misanthropy.collections_of_optimizations.core.CognitionInfectionCache;
import net.minecraft.world.item.crafting.RecipeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Loaded or replaced recipes make the stored infection results stale. */
@Mixin(RecipeManager.class)
public abstract class MixinCognitionRecipeGeneration {
    @Inject(method = {"apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", "replaceRecipes"}, at = @At("HEAD"), require = 0)
    private void coo$newRecipes(CallbackInfo ci) {
        CognitionInfectionCache.invalidate();
    }
}
