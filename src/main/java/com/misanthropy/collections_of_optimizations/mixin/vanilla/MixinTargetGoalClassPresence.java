package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * "Attack the nearest X" goals list every X around the mob a couple of times a second. When the whole level holds no
 * X at all (no villagers, no turtles, no chickens...), the search can only find nothing: say so without searching.
 */
@Mixin(NearestAttackableTargetGoal.class)
public abstract class MixinTargetGoalClassPresence extends TargetGoal {
    @Shadow
    @Final
    protected Class<?> targetType;
    @Shadow
    @Nullable
    protected LivingEntity target;

    private MixinTargetGoalClassPresence(Mob mob, boolean mustSee) {
        super(mob, mustSee);
    }

    @Inject(method = "findTarget", at = @At("HEAD"), cancellable = true)
    private void coo$noneInLevel(CallbackInfo ci) {
        this.coo$verifying = false;
        if (CoOConfig.vanillaClassPresenceGoals && this.targetType != Player.class && this.targetType != ServerPlayer.class
                && this.mob.level() instanceof ClassPresence.Holder holder && holder.coo$classPresence().none(this.targetType)) {
            if (ClassPresence.VERIFY) {
                this.coo$verifying = true;
                return;
            }
            this.target = null;
            ci.cancel();
        }
    }

    @org.spongepowered.asm.mixin.Unique
    private boolean coo$verifying;

    @Inject(method = "findTarget", at = @At("TAIL"))
    private void coo$verify(CallbackInfo ci) {
        if (this.coo$verifying) {
            this.coo$verifying = false;
            ClassPresence.verify(this.targetType, this.target);
        }
    }
}
