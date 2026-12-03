package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.IdleEntities;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Experience orbs lying still on the ground stop running their tick. They keep ageing, wake up for the once a second
 * check where they merge and look for a player, and wake up on any change. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = ExperienceOrb.class, remap = false)
public abstract class MixinExperienceOrbIdle {

    @Shadow
    private int age;
    @Shadow
    private Player followingPlayer;

    public boolean coo$skipTick() {
        ExperienceOrb self = (ExperienceOrb) (Object) this;
        if (!IdleEntities.asleep(self)) {
            if ((self.tickCount & 3) != 2 || !CoOConfig.vanillaSleepIdleOrbs || this.followingPlayer != null
                    || self.getClass() != ExperienceOrb.class) {
                return false;
            }
            IdleEntities.trySleep(self, true, true);
            if (!IdleEntities.asleep(self)) {
                return false;
            }
        }
        if (CoOConfig.vanillaSleepIdleOrbs && this.coo$keepSleeping(self)) {
            return true;
        }
        ((IdleEntities.State) self).coo$wake();
        return false;
    }

    @Unique
    private boolean coo$keepSleeping(ExperienceOrb self) {
        // vanilla scans for players and orbs to merge with when tickCount % 20 == 1: run the real tick then
        if (self.tickCount % 20 == 1 || !IdleEntities.stillIdle(self)) {
            return false;
        }
        if (((self.tickCount + self.getId()) & 3) == 0 && !IdleEntities.settled(self, true, true)) {
            return false;
        }
        if (this.age + 1 >= 6000) {
            return false;
        }
        this.age++;
        return true;
    }
}
