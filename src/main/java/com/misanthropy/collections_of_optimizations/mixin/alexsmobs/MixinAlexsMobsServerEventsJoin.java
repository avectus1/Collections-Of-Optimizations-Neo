package com.misanthropy.collections_of_optimizations.mixin.alexsmobs;

import com.github.alexthe666.alexsmobs.event.ServerEvents;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.AlexsMobsGoalTweaks;
import net.minecraft.world.entity.monster.Creeper;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerEvents.class, remap = false)
public abstract class MixinAlexsMobsServerEventsJoin {

    // the unofficial port adds these goals when the mob joins the level instead of when it spawns
    @Inject(method = "onEntityJoinLevel", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipCreeperAvoidGoals(EntityJoinLevelEvent event, CallbackInfo ci) {
        if (CoOConfig.alexsmobsSkipCreeperAvoidGoals && event.getEntity() instanceof Creeper) {
            ci.cancel();
        }
    }

    @ModifyArg(
            method = "onEntityJoinLevel",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ai/goal/target/NearestAttackableTargetGoal;<init>(Lnet/minecraft/world/entity/Mob;Ljava/lang/Class;IZZLjava/util/function/Predicate;)V"
            ),
            index = 2,
            require = 0
    )
    private static int coo$throttleSpiderFlyScan(int randomInterval) {
        return AlexsMobsGoalTweaks.spiderFlyInterval(randomInterval);
    }
}
