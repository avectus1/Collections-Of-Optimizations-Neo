package com.misanthropy.collections_of_optimizations.mixin.alexscaves;

import com.bawnorton.mixinsquared.TargetHandler;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CaveBiomeGate;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = {MultiNoiseBiomeSource.class},
   priority = 1500,
   remap = false
)
public abstract class MixinACSkipDisabledCaveBiomes {
   @Unique
   private ResourceKey<Level> coo$dimension;

   // Alex's Caves adds this setter to the biome source and calls it for each dimension it is used in
   @Inject(method = "setLastSampledDimension", at = @At("HEAD"), require = 0)
   private void coo$rememberDimension(ResourceKey<Level> dimension, CallbackInfo ci) {
      this.coo$dimension = dimension;
   }

   @TargetHandler(
      mixin = "com.github.alexmodguy.alexscaves.mixin.MultiNoiseBiomeSourceMixin",
      name = "ac_getNoiseBiomeCoords"
   )
   @WrapMethod(method = "@MixinSquared:Handler", require = 0)
   private void coo$skipWhenAllCaveBiomesDisabled(int x, int y, int z, Sampler sampler, CallbackInfoReturnable<Holder<Biome>> cir, Operation<Void> original) {
      if (CoOConfig.alexscavesSkipDisabledBiomeHook && CaveBiomeGate.allDisabled) {
         return;
      }
      // no cave biome is allowed in this dimension, so Alex's Caves would sample the climate and change nothing
      if (CoOConfig.alexscavesSkipUnlistedDimensionHook && CaveBiomeGate.dimensionUnlisted(this.coo$dimension)) {
         return;
      }
      original.call(x, y, z, sampler, cir);
   }
}
