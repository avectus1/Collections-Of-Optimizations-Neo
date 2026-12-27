package com.misanthropy.collections_of_optimizations.mixin.hedgesbestiary;

import com.hedge.hedges_bestiary.config.HBConfig;
import com.hedge.hedges_bestiary.entity.types.HBTamableAnimal;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The tempt goal looked for the nearest player holding food (every other tick, for nine mobs) before checking
 * whether breeding needs the mob tamed, which throws the search away for every wild one. Same answers.
 */
@Pseudo
@Mixin(targets = "com.hedge.hedges_bestiary.entity.ai.goal.HBTemptGoal", remap = false)
public abstract class MixinHBTemptGoal {
    @Shadow @Final private HBTamableAnimal animal;

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$checkTameFirst(CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.hedgesbestiaryTemptCheckTameFirst && HBConfig.BREEDING_REQUIRES_TAME
                && !(this.animal.isTamable() && this.animal.isTame() && this.animal.getOwner() != null)) {
            cir.setReturnValue(false);
        }
    }
}
