package com.misanthropy.collections_of_optimizations.mixin.fdlib;

import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = SoundManager.class, remap = false)
public interface SoundManagerEngineAccessor {
    @Accessor("soundEngine")
    SoundEngine coo$soundEngine();
}
