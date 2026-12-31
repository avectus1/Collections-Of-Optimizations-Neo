package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.server.entity.MowzieEntity;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.MowzieThreatScan;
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

/**
 * Flee goals from a Mowzie mob (the ones Mowzie adds to every animal and villager) share one search per mob and tick
 * and stop right there when no Mowzie mob is around. With none in the shared area, the goal's own search would find
 * nothing either, so the answer is the same.
 */
@Mixin(AvoidEntityGoal.class)
public abstract class MixinMowzieAvoidThreatScan {
    @Shadow
    @Final
    protected PathfinderMob mob;
    @Shadow
    @Final
    protected Class<?> avoidClass;
    @Shadow
    @Final
    private float maxDist;
    @Shadow
    @Nullable
    protected LivingEntity toAvoid;

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
    private void coo$noMowzieMobNear(CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.mowziesmobsSharedThreatScan && this.maxDist <= MowzieThreatScan.REACH
                && MowzieEntity.class.isAssignableFrom(this.avoidClass) && MowzieThreatScan.noneNear(this.mob)) {
            this.toAvoid = null;
            cir.setReturnValue(false);
        }
    }
}
