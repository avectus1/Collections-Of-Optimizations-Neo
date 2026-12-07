package com.misanthropy.collections_of_optimizations.core;

import com.github.alexmodguy.alexscaves.server.config.BiomeGenerationConfig;
import com.github.alexmodguy.alexscaves.server.config.BiomeGenerationNoiseCondition;
import com.misanthropy.collections_of_optimizations.mixin.alexscaves.ACBiomeConditionAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class CaveBiomeGate {
    public static volatile boolean allDisabled;
    // dimension names any enabled cave biome can generate in, or null when that cannot be told
    public static volatile Set<String> listedDimensions;

    private CaveBiomeGate() {
    }

    public static void refresh() {
        allDisabled = !BiomeGenerationConfig.BIOMES.isEmpty()
                && BiomeGenerationConfig.BIOMES.values().stream().allMatch(BiomeGenerationNoiseCondition::isDisabledCompletely);
        Set<String> listed = new HashSet<>();
        boolean known = !BiomeGenerationConfig.BIOMES.isEmpty();
        for (BiomeGenerationNoiseCondition condition : BiomeGenerationConfig.BIOMES.values()) {
            if (condition.isDisabledCompletely()) {
                continue;
            }
            List<String> names;
            try {
                names = ((ACBiomeConditionAccess) condition).coo$getDimensions();
            } catch (Throwable t) {
                names = null;
            }
            // the unofficial port lets a biome with no dimension list generate in every dimension
            if (names == null || names.isEmpty()) {
                known = false;
                break;
            }
            listed.addAll(names);
        }
        listedDimensions = known ? listed : null;
    }

    public static boolean dimensionUnlisted(ResourceKey<Level> dimension) {
        Set<String> listed = listedDimensions;
        // Alex's Caves compares the dimension's id as text, so this does too
        return dimension != null && listed != null && !listed.contains(dimension.location().toString());
    }
}
