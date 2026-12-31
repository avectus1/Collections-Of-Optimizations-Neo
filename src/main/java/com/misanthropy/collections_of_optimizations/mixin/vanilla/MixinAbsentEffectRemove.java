package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.VanillaOverrideChecks;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Many mods remove an effect from mobs every tick "just in case". Removing an effect the mob doesn't have still posts
 * NeoForge's effect removal event to every listener before finding nothing to remove. Answer false right away when
 * the mob doesn't have it (and its class doesn't change how effects are removed). The one difference: that event is
 * no longer posted for an effect that wasn't there.
 */
@Mixin(LivingEntity.class)
public abstract class MixinAbsentEffectRemove {
    @Shadow
    @Final
    private Map<Holder<MobEffect>, MobEffectInstance> activeEffects;

    @Inject(method = "removeEffect(Lnet/minecraft/core/Holder;)Z", at = @At("HEAD"), cancellable = true)
    private void coo$absent(Holder<MobEffect> effect, CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.vanillaSkipAbsentEffectRemoval && !this.activeEffects.containsKey(effect)
                && VanillaOverrideChecks.stockEffectRemoval(this.getClass())) {
            cir.setReturnValue(false);
        }
    }
}
