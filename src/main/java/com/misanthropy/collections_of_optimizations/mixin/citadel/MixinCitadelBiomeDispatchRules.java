package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.BiomeDispatchSurfaceRule;
import java.util.List;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** Citadel's merged overworld surface rules run only the registered rules for each block's biome. See BiomeDispatchSurfaceRule. */
@Pseudo
@Mixin(targets = "com.github.alexthe666.citadel.server.generation.SurfaceRulesManager", remap = false)
public abstract class MixinCitadelBiomeDispatchRules {
    @org.spongepowered.asm.mixin.Unique
    private static volatile Object[] coo$lastDispatch;

    @WrapMethod(method = "mergeRules", require = 0)
    private static SurfaceRules.RuleSource coo$dispatchByBiome(SurfaceRules.RuleSource prev, List<SurfaceRules.RuleSource> toMerge, Operation<SurfaceRules.RuleSource> original) {
        if (!CoOConfig.citadelBiomeDispatchSurfaceRules) {
            return original.call(prev, toMerge);
        }
        // Built once per rule tree; Citadel UP merges again for every chunk.
        Object[] last = coo$lastDispatch;
        if (last != null && last[0] == prev && last[1] == toMerge && (int) last[2] == toMerge.size()) {
            return (SurfaceRules.RuleSource) last[3];
        }
        SurfaceRules.RuleSource merged = original.call(prev, toMerge);
        if (merged == prev) {
            return merged;
        }
        SurfaceRules.RuleSource dispatch = BiomeDispatchSurfaceRule.of(prev, toMerge, merged);
        SurfaceRules.RuleSource result = dispatch != null ? dispatch : merged;
        coo$lastDispatch = new Object[]{prev, toMerge, toMerge.size(), result};
        return result;
    }
}
