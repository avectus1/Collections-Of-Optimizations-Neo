package com.misanthropy.collections_of_optimizations.mixin.soulsweapons;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SoulsEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.soulsweaponry.api.entitystats.EntityPosture;
import net.soulsweaponry.config.ConfigConstructor;
import net.soulsweaponry.events.LivingEntityTickHandler;
import net.soulsweaponry.registry.AttributeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Soulslike Weaponry's posture, bleed and frost tick runs for every living entity on both sides every tick: it reads
 * (and creates) the entity's data and works out its max posture (stats lookup, attribute, size). For a mob with no
 * posture, bleed or frost, on a tick that is not a frost reduction tick, none of its branches can do anything (with
 * the default kind of config: positive max bleed and frost, non-negative base posture and posture bonus), so skip it.
 */
@Mixin(value = LivingEntityTickHandler.class, remap = false)
public abstract class MixinSWIdleLivingTick {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void coo$skipIdle(LivingEntity entity, CallbackInfoReturnable<InteractionResult> cir) {
        if (!CoOConfig.soulsweaponsSkipIdleBuildupTick || entity instanceof Player || !SoulsEntityData.available(entity)) {
            return;
        }
        int frostInterval = (int) ConfigConstructor.frost_reduction_interval;
        if (frostInterval < 1 || (int) ConfigConstructor.posture_loss_reduction_interval < 1 || (int) ConfigConstructor.bleed_reduction_interval < 1
                || entity.tickCount % frostInterval == 0
                || (int) ConfigConstructor.max_bleed < 1 || (int) ConfigConstructor.max_frost_buildup < 1 || EntityPosture.BASE_POSTURE < 0) {
            return;
        }
        CompoundTag data = SoulsEntityData.peek(entity);
        if (data != null && (data.getInt("posture") > 0 || data.getInt("bleed") > 0 || data.getInt("frost_status") > 0)) {
            return;
        }
        AttributeInstance bonus = entity.getAttribute(AttributeRegistry.BASE_POSTURE_INCREASE);
        if (bonus != null && bonus.getValue() < 0.0) {
            return;
        }
        cir.setReturnValue(InteractionResult.PASS);
    }
}
