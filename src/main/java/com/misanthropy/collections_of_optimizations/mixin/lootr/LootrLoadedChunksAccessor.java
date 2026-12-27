package com.misanthropy.collections_of_optimizations.mixin.lootr;

import java.util.Map;
import java.util.Set;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "noobanidus.mods.lootr.common.chunk.LoadedChunks", remap = false)
public interface LootrLoadedChunksAccessor {
    @Accessor("LOADED_CHUNKS")
    static Map<ResourceKey<Level>, Set<ChunkPos>> coo$loadedChunks() {
        throw new AssertionError();
    }
}
