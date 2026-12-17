package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

/**
 * Citadel adds its registered surface rules (Alex's Caves biomes and others) to the overworld's for every chunk, and
 * finds its cached merge in a synchronized map keyed by the rule tree itself, so each chunk hashes the whole tree
 * (records hash every part) under a lock all generation threads share. The same tree object comes in every time, so
 * answer by identity first. Same merged rules.
 */
@Pseudo
@Mixin(targets = "com.github.alexthe666.citadel.server.generation.SurfaceRulesManager", remap = false)
public abstract class MixinCitadelMergedSurfaceRules {
    @Unique
    private static volatile Object[] coo$last;

    @WrapMethod(method = "mergeOverworldRules")
    private static SurfaceRules.RuleSource coo$sameTree(SurfaceRules.RuleSource rules, Operation<SurfaceRules.RuleSource> original) {
        if (!CoOConfig.citadelIdentityMergedRules) {
            return original.call(rules);
        }
        Object[] last = coo$last;
        if (last != null && last[0] == rules) {
            return (SurfaceRules.RuleSource) last[1];
        }
        SurfaceRules.RuleSource merged = original.call(rules);
        coo$last = new Object[]{rules, merged};
        return merged;
    }
}
