package com.misanthropy.collections_of_optimizations.mixin.hedgesbestiary;

import com.hedge.hedges_bestiary.entity.types.TamableFlyer;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * The Dawn Dove and Zappet swapped in the ground navigator while flying and the flying one while on the ground,
 * so until their first flight they built a new navigator, move control and look control every tick and dropped
 * their path. They now get the navigator that matches whether they fly, as they already do after a landing.
 */
@Pseudo
@Mixin(targets = "com.hedge.hedges_bestiary.entity.types.TamableFlyer", remap = false)
public abstract class MixinHBFlyerNavigation {
    @ModifyArg(method = "tickFlight", require = 0, at = @At(value = "INVOKE",
            target = "Lcom/hedge/hedges_bestiary/entity/types/TamableFlyer;switchNav(Z)V"))
    private boolean coo$matchNavigationToFlight(boolean flying) {
        return CoOConfig.hedgesbestiaryFixFlyerNavigationLoop ? ((TamableFlyer) (Object) this).isFlying() : flying;
    }
}
