package com.misanthropy.collections_of_optimizations.mixin.snuffles;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * A sheared Snuffle counts down to regrowing its fluff on both sides, but the client never gets the timer, so it
 * regrew the fluff on its own right away and showed a fluffy Snuffle the server still saw as sheared. Only the
 * server regrows it now; the client gets the change through the synced fluff flag.
 */
@Pseudo
@Mixin(targets = "mod.schnappdragon.snuffles.common.entity.animal.Snuffle", remap = false)
public abstract class MixinSnuffleFluffRegrow {
    @ModifyExpressionValue(method = "tick", require = 0, at = @At(value = "INVOKE",
            target = "Lmod/schnappdragon/snuffles/common/entity/animal/Snuffle;hasFluff()Z"))
    private boolean coo$serverOnlyFluffRegrow(boolean original) {
        if (original || !CoOConfig.snufflesServerSideFluffRegrow) {
            return original;
        }
        return ((Entity) (Object) this).level().isClientSide;
    }
}
