package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ServerLevel.class)
public abstract class MixinServerLevelClassPresence implements ClassPresence.Holder {
    @Unique
    private final ClassPresence coo$classPresence = new ClassPresence();

    @Override
    public ClassPresence coo$classPresence() {
        return this.coo$classPresence;
    }
}
