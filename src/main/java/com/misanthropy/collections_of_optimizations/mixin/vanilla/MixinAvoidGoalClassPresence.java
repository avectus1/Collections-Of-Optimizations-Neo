package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** "Flee from X" goals answer no right away when the whole level holds no X. */
@Mixin(AvoidEntityGoal.class)
public abstract class MixinAvoidGoalClassPresence {
    @Shadow
    @Final
    protected PathfinderMob mob;
    @Shadow
    @Final
    protected Class<?> avoidClass;
    @Shadow
    @Nullable
    protected LivingEntity toAvoid;

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
    private void coo$noneInLevel(CallbackInfoReturnable<Boolean> cir) {
        this.coo$verifying = false;
        if (CoOConfig.vanillaClassPresenceGoals && this.mob.level() instanceof ClassPresence.Holder holder
                && holder.coo$classPresence().none(this.avoidClass)) {
            if (ClassPresence.VERIFY) {
                this.coo$verifying = true;
                return;
            }
            this.toAvoid = null;
            cir.setReturnValue(false);
        }
    }

    @org.spongepowered.asm.mixin.Unique
    private boolean coo$verifying;

    @Inject(method = "canUse", at = @At("RETURN"))
    private void coo$verify(CallbackInfoReturnable<Boolean> cir) {
        if (this.coo$verifying) {
            this.coo$verifying = false;
            ClassPresence.verify(this.avoidClass, this.toAvoid);
        }
    }
}
