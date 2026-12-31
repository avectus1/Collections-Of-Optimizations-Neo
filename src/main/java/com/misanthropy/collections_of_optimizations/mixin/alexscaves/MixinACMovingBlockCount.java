package com.misanthropy.collections_of_optimizations.mixin.alexscaves;

import com.github.alexmodguy.alexscaves.server.entity.item.AbstractMovingBlockEntity;
import com.misanthropy.collections_of_optimizations.core.MovingBlockCount;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

/** Keeps the level's count of moving blocks (magnet blocks, falling trees, crushed blocks) as they are tracked and untracked. */
@Mixin(value = AbstractMovingBlockEntity.class, remap = false)
public abstract class MixinACMovingBlockCount extends Entity {
    protected MixinACMovingBlockCount(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        if (this.level() instanceof MovingBlockCount count) {
            count.coo$addMovingBlocks(1);
        }
    }

    @Override
    public void onRemovedFromLevel() {
        super.onRemovedFromLevel();
        if (this.level() instanceof MovingBlockCount count) {
            count.coo$addMovingBlocks(-1);
        }
    }
}
