package com.misanthropy.collections_of_optimizations.mixin.luminousbeasts;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ModEntityFilter;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The mod's animation sync handler runs for every entity in the world, on both sides, every tick, and checks each
 * against all thirty nine of its mob classes before doing nothing. Anything that is not one of its mobs is turned
 * away with one cached class check; its own mobs get exactly the stock handling.
 */
@Pseudo
@Mixin(targets = "net.mcreator.luminousbeasts.init.EntityAnimationFactory", remap = false)
public abstract class MixinLbAnimationSyncFilter {
    @Inject(method = "onEntityTick", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipForeignEntities(EntityTickEvent.Pre event, CallbackInfo ci) {
        if (CoOConfig.luminousbeastsSkipForeignAnimationSync && event != null && event.getEntity() != null
                && !ModEntityFilter.LUMINOUS_BEASTS.matches(event.getEntity())) {
            ci.cancel();
        }
    }
}
