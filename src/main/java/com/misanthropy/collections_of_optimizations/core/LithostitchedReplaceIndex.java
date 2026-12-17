package com.misanthropy.collections_of_optimizations.core;

import dev.worldgen.lithostitched.impl.worldgen.biomeinjector.ReplacePartially;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.Holder;

/** Lithostitched partial replacements that target each biome, in their original order (see MixinInjectorRegionOnDemand). */
public final class LithostitchedReplaceIndex {
    public final List<?> source;
    private final ConcurrentHashMap<Holder<?>, List<?>> byBiome = new ConcurrentHashMap<>();

    public LithostitchedReplaceIndex(List<?> source) {
        this.source = source;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<?> forBiome(Holder<?> biome) {
        List<?> cached = byBiome.get(biome);
        if (cached == null) {
            List<Object> picked = new ArrayList<>();
            for (Object injector : source) {
                if (((ReplacePartially) injector).targets().contains((Holder) biome)) {
                    picked.add(injector);
                }
            }
            cached = picked.size() == source.size() ? source : List.copyOf(picked);
            byBiome.putIfAbsent(biome, cached);
        }
        return cached;
    }
}
