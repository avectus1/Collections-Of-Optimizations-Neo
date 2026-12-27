package com.misanthropy.collections_of_optimizations.mixin.simplyswords;

import com.misanthropy.collections_of_optimizations.core.SwarmBeeCount;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = Level.class, remap = false)
public abstract class MixinLevelSwarmBeeCount implements SwarmBeeCount {
    @Unique
    private int coo$swarmBees;

    @Override
    public int coo$swarmBees() {
        return this.coo$swarmBees;
    }

    @Override
    public void coo$addSwarmBees(int delta) {
        this.coo$swarmBees += delta;
    }
}
