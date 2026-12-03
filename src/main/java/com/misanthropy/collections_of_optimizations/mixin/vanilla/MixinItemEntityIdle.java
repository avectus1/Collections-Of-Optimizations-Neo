package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.IdleEntities;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Dropped items lying still on a plain floor stop running their tick. They keep counting their despawn age and pickup
 * delay, still merge with neighbours every 40 ticks, can be picked up by players and hoppers, and wake on any change.
 * Items with their own NeoForge onEntityItemUpdate hook never sleep. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = ItemEntity.class, remap = false)
public abstract class MixinItemEntityIdle {

    @Shadow
    private int age;
    @Shadow
    private int pickupDelay;
    @Shadow
    public int lifespan;

    @Shadow
    private boolean isMergable() {
        throw new AssertionError();
    }

    @Shadow
    private void mergeWithNeighbours() {
        throw new AssertionError();
    }

    @Shadow
    private void tryToMerge(ItemEntity other) {
        throw new AssertionError();
    }

    public boolean coo$mergeable() {
        return this.isMergable();
    }

    public boolean coo$skipTick() {
        ItemEntity self = (ItemEntity) (Object) this;
        if (!IdleEntities.asleep(self)) {
            if ((self.tickCount & 7) != 0 || !CoOConfig.vanillaSleepIdleItems || self.getClass() != ItemEntity.class) {
                return false;
            }
            ItemStack stack = self.getItem();
            if (stack.isEmpty() || IdleEntities.itemHasUpdateHook(stack.getItem())) {
                return false;
            }
            IdleEntities.trySleep(self, true, true);
            if (!IdleEntities.asleep(self)) {
                return false;
            }
            if (CoOConfig.vanillaMergeSettledItems && this.isMergable()) {
                for (ItemEntity other : self.level().getEntitiesOfClass(ItemEntity.class, self.getBoundingBox().inflate(1.0D, 0.25D, 1.0D),
                        o -> o != self && IdleEntities.asleep(o) && ((IdleEntities.State) o).coo$mergeable())) {
                    this.tryToMerge(other);
                    if (self.isRemoved()) {
                        return true;
                    }
                }
            }
        }
        if (CoOConfig.vanillaSleepIdleItems && this.coo$keepSleeping(self)) {
            return true;
        }
        ((IdleEntities.State) self).coo$wake();
        return false;
    }

    @Unique
    private boolean coo$keepSleeping(ItemEntity self) {
        if (!IdleEntities.stillIdle(self)) {
            return false;
        }
        if (((self.tickCount + self.getId()) & 3) == 0 && (!IdleEntities.settled(self, true, true) || self.getItem().isEmpty())) {
            return false;
        }
        int currentAge = this.age;
        // let the real tick handle despawning (and NeoForge's item expire event)
        if (currentAge != -32768 && currentAge + 1 >= this.lifespan) {
            return false;
        }
        if (currentAge != -32768) {
            this.age = currentAge + 1;
        }
        if (this.pickupDelay > 0 && this.pickupDelay != 32767) {
            this.pickupDelay--;
        }
        if (self.tickCount % 40 == 0 && this.isMergable()) {
            this.mergeWithNeighbours();
        }
        return true;
    }
}
