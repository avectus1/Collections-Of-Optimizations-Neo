package com.misanthropy.collections_of_optimizations.mixin.fdlib;

import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngineExecutor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = SoundEngine.class, remap = false)
public interface SoundEngineExecutorAccessor {
    @Accessor("executor")
    SoundEngineExecutor coo$executor();
}
