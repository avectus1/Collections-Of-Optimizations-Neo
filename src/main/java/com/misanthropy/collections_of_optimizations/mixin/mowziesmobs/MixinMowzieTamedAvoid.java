package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.server.ai.AvoidEntityIfNotTamedGoal;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Tamed animals never flee from Mowzie mobs, but Mowzie searched for one first and checked taming after. */
@Mixin(value = AvoidEntityIfNotTamedGoal.class, remap = false)
public abstract class MixinMowzieTamedAvoid {
    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true, remap = true)
    private void coo$tamedFirst(CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.mowziesmobsTamedAvoidFirst && ((AvoidEntityGoalAccessor) this).coo$mob() instanceof TamableAnimal pet && pet.isTame()) {
            cir.setReturnValue(false);
        }
    }
}
