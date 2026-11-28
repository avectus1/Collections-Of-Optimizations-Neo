package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Optional gameplay tweak, off by default: lets the player eat food (and cake) with a full hunger bar.
 * Player.canEat is the single check both the client (to start eating) and the server use.
 */
@Mixin(value = Player.class, remap = false)
public abstract class MixinPlayerEatWhenFull {
    @Inject(method = "canEat(Z)Z", at = @At("HEAD"), cancellable = true)
    private void coo$eatWhenFull(boolean canAlwaysEat, CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.vanillaEatWhenFull) {
            cir.setReturnValue(true);
        }
    }
}
