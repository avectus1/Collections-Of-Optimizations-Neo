package com.misanthropy.collections_of_optimizations.mixin.continuity;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.SingleThreadedRandomSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Continuity's connected-texture and emissive passes make a new RandomSource for every block they mesh. That is
 * vanilla's thread-safe kind: creating it bumps a seed counter shared by every meshing thread, and every number it
 * gives out goes through an atomic update. Both passes set the seed before using it and keep it to the one thread,
 * so give them vanilla's single-threaded source instead, which runs the same generator: same seed, same numbers,
 * same model variants.
 */
@Pseudo
@Mixin(targets = {"me.pepperbell.continuity.client.model.CtmBakedModel", "me.pepperbell.continuity.client.model.EmissiveBakedModel"}, remap = false)
public abstract class MixinContinuityPlainRandom {

    @Redirect(method = "process", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/util/RandomSource;create()Lnet/minecraft/util/RandomSource;"))
    private RandomSource coo$plainRandom() {
        return CoOConfig.continuityPlainRandom ? new SingleThreadedRandomSource(0L) : RandomSource.create();
    }
}
