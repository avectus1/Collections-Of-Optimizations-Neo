package com.misanthropy.collections_of_optimizations.mixin.alexscaves;

import com.misanthropy.collections_of_optimizations.core.MovingBlockCount;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = Level.class, remap = false)
public abstract class MixinLevelMovingBlockCount implements MovingBlockCount {
    @Unique
    private int coo$movingBlocks;

    @Override
    public int coo$movingBlocks() {
        return this.coo$movingBlocks;
    }

    @Override
    public void coo$addMovingBlocks(int delta) {
        this.coo$movingBlocks += delta;
    }
}
