package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.IdleEntities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.SpectralArrow;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Plain and spectral arrows stuck in a block stop running their tick. They keep their despawn timer and in-ground time
 * and wake on the same tick as before when the block they are stuck in changes or they catch fire. Tipped arrows wait
 * until they have turned into plain arrows (600 ticks in the ground) before sleeping.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = AbstractArrow.class, remap = false)
public abstract class MixinAbstractArrowIdle {

    @Shadow
    protected boolean inGround;
    @Shadow
    protected int inGroundTime;
    @Shadow
    private int life;
    @Shadow
    private BlockState lastState;
    @Shadow
    public int shakeTime;

    @Shadow
    public abstract boolean isNoPhysics();

    public boolean coo$skipTick() {
        AbstractArrow self = (AbstractArrow) (Object) this;
        if (!IdleEntities.asleep(self) && !this.coo$settle(self)) {
            return false;
        }
        if (CoOConfig.vanillaSleepIdleArrows && this.coo$keepSleeping(self)) {
            return true;
        }
        ((IdleEntities.State) self).coo$wake();
        return false;
    }

    @Unique
    private boolean coo$settle(AbstractArrow self) {
        if ((self.tickCount & 7) != 0 || !CoOConfig.vanillaSleepIdleArrows || !this.inGround || this.inGroundTime < 8 || this.shakeTime > 0) {
            return false;
        }
        Class<?> type = self.getClass();
        if (type != Arrow.class && type != SpectralArrow.class) {
            return false;
        }
        if (self.level().isClientSide || self.isRemoved() || self.isOnFire() || this.isNoPhysics() || self.isVehicle() || self.isPassenger()) {
            return false;
        }
        if (type == Arrow.class && this.inGroundTime < 600
                && !self.getPickupItemStackOrigin().getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).equals(PotionContents.EMPTY)) {
            return false;
        }
        BlockState state = self.level().getBlockState(self.blockPosition());
        if (state != this.lastState || state.isAir()) {
            return false;
        }
        ((IdleEntities.State) self).coo$sleep(self.position(), self.getDeltaMovement(), state, state);
        return true;
    }

    @Unique
    private boolean coo$keepSleeping(AbstractArrow self) {
        if (!IdleEntities.stillIdle(self) || this.life + 1 >= 1200) {
            return false;
        }
        if (((self.tickCount + self.getId()) & 3) == 0 && self.isOnFire()) {
            return false;
        }
        this.life++;
        this.inGroundTime++;
        return true;
    }
}
