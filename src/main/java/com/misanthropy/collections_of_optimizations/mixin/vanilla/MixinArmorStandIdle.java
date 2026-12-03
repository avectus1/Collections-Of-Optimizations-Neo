package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.IdleEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Armor stands that stand still and have nothing going on (no damage, effects, arrows, missing air) stop running their
 * living entity tick. They wake when a player uses or hits one, when its equipment or data changes, or when it is moved.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = ArmorStand.class, remap = false)
public abstract class MixinArmorStandIdle {

    public boolean coo$skipTick() {
        ArmorStand self = (ArmorStand) (Object) this;
        if (!IdleEntities.asleep(self)) {
            if ((self.tickCount & 7) != 0 || !CoOConfig.vanillaSleepIdleArmorStands || self.getClass() != ArmorStand.class || !coo$quiet(self)) {
                return false;
            }
            IdleEntities.trySleep(self, coo$hasGravity(self), false);
            if (!IdleEntities.asleep(self)) {
                return false;
            }
        }
        if (CoOConfig.vanillaSleepIdleArmorStands && coo$keepSleeping(self)) {
            return true;
        }
        ((IdleEntities.State) self).coo$wake();
        return false;
    }

    @Inject(method = "interactAt", at = @At("HEAD"), require = 0)
    private void coo$wakeOnInteract(Player player, Vec3 vec, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ((IdleEntities.State) this).coo$wake();
    }

    @Inject(method = "hurt", at = @At("HEAD"), require = 0)
    private void coo$wakeOnHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        ((IdleEntities.State) this).coo$wake();
    }

    @Inject(method = "setItemSlot", at = @At("HEAD"), require = 0)
    private void coo$wakeOnEquip(EquipmentSlot slot, ItemStack stack, CallbackInfo ci) {
        ((IdleEntities.State) this).coo$wake();
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"), require = 0)
    private void coo$wakeOnLoad(CompoundTag tag, CallbackInfo ci) {
        ((IdleEntities.State) this).coo$wake();
    }

    @Unique
    private static boolean coo$hasGravity(ArmorStand stand) {
        return !stand.isNoGravity() && !stand.isMarker();
    }

    @Unique
    private static boolean coo$quiet(ArmorStand stand) {
        return stand.isAlive() && stand.hurtTime == 0 && stand.deathTime == 0 && stand.getActiveEffectsMap().isEmpty()
                && stand.getArrowCount() == 0 && stand.getAirSupply() >= stand.getMaxAirSupply();
    }

    @Unique
    private static boolean coo$keepSleeping(ArmorStand stand) {
        if (!IdleEntities.stillIdle(stand)) {
            return false;
        }
        return ((stand.tickCount + stand.getId()) & 3) != 0
                || (IdleEntities.settled(stand, coo$hasGravity(stand), false) && coo$quiet(stand));
    }
}
