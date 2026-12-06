package com.misanthropy.collections_of_optimizations.mixin.undergarden;

import com.misanthropy.collections_of_optimizations.core.UgInfectionSyncState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = LivingEntity.class, remap = false)
public abstract class MixinUgLivingInfectionState implements UgInfectionSyncState {
    @Unique
    private boolean coo$ugSentClean;

    @Override
    public boolean coo$ugSentClean() {
        return this.coo$ugSentClean;
    }

    @Override
    public void coo$ugSetSentClean(boolean clean) {
        this.coo$ugSentClean = clean;
    }
}
