package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/** Server and client levels both keep their entity counts by class (filled by their entity tracking callbacks). */
@Mixin(Level.class)
public abstract class MixinLevelClassPresence implements ClassPresence.Holder {
    @Unique
    private final ClassPresence coo$classPresence = new ClassPresence();

    @Override
    public ClassPresence coo$classPresence() {
        return this.coo$classPresence;
    }
}
