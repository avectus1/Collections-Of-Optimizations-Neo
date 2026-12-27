package com.misanthropy.collections_of_optimizations.mixin.simplyswords;

import com.misanthropy.collections_of_optimizations.core.SwarmBeeCount;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** Keeps the level's count of Simply Swords bees as they join and leave it. */
@Pseudo
@Mixin(targets = "net.sweenus.simplyswords.entity.SimplySwordsBeeEntity", remap = false)
public abstract class MixinSSBeeCount extends Bee {
    protected MixinSSBeeCount(EntityType<? extends Bee> type, Level level) {
        super(type, level);
    }

    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        if (!this.level().isClientSide && this.level() instanceof SwarmBeeCount count) {
            count.coo$addSwarmBees(1);
        }
    }

    @Override
    public void onRemovedFromLevel() {
        super.onRemovedFromLevel();
        if (!this.level().isClientSide && this.level() instanceof SwarmBeeCount count) {
            count.coo$addSwarmBees(-1);
        }
    }
}
