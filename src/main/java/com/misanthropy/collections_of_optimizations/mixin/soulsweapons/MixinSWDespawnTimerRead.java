package com.misanthropy.collections_of_optimizations.mixin.soulsweapons;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SoulsEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.soulsweaponry.entitydata.DespawnTimerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Soulslike Weaponry checks the Chungus despawn timer of every entity (items, arrows, everything) every tick, and the
 * check writes a zero timer into a data tag it creates for that entity, which is then saved with it. Read it without
 * creating or writing anything; a missing timer reads as zero either way.
 */
@Mixin(value = DespawnTimerData.class, remap = false)
public abstract class MixinSWDespawnTimerRead {
    @Inject(method = "getDespawnTicks", at = @At("HEAD"), cancellable = true)
    private static void coo$readOnly(Entity entity, CallbackInfoReturnable<Integer> cir) {
        if (CoOConfig.soulsweaponsLeanDespawnTimer && !(entity instanceof Player) && SoulsEntityData.available(entity)) {
            CompoundTag data = SoulsEntityData.peek(entity);
            cir.setReturnValue(data == null ? 0 : data.getInt(DespawnTimerData.DESPAWN_ID));
        }
    }
}
