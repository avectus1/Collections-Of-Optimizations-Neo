package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SurfaceLazyAccess;
import java.util.IdentityHashMap;
import java.util.List;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

/**
 * Modded overworlds build surface rule sequences with one branch per biome ("if biome is X then ..."), and every
 * block of every column walks them, testing biome after biome. A biome test only depends on the biome, so this
 * sequence remembers, per biome it has seen in this chunk, which of its biome branches pass, and goes straight to
 * those. Every other entry runs as before, in the same order, so the first rule that places a block is the same.
 * Only vanilla's own biome condition is treated this way; a sequence touched by another thread runs the plain way.
 */
@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$SequenceRule")
public abstract class MixinSurfaceSequenceBiomeDispatch {
    @Unique
    private static final String COO$BIOME_CONDITION = "net.minecraft.world.level.levelgen.SurfaceRules$BiomeConditionSource$1BiomeCondition";

    @Shadow @Final private List<SurfaceRules.SurfaceRule> rules;

    @Unique private boolean coo$prepared;
    @Unique private SurfaceRules.SurfaceRule[] coo$entries;
    @Unique private SurfaceRules.Condition[] coo$biomeTests;
    @Unique private SurfaceRules.SurfaceRule[] coo$followups;
    @Unique private SurfaceLazyAccess.Context coo$context;
    @Unique private Thread coo$owner;
    @Unique private IdentityHashMap<Object, byte[]> coo$byBiome;
    @Unique private Object coo$lastBiome;
    @Unique private byte[] coo$lastPass;

    /**
     * @author Collections of Optimizations
     * @reason Biome branches are answered once per biome (see class comment). With the option off, or for a
     * sequence that has no vanilla biome branches, this is the original loop.
     */
    @Overwrite
    public BlockState tryApply(int x, int y, int z) {
        if (!CoOConfig.vanillaSurfaceBiomeDispatch) {
            for (SurfaceRules.SurfaceRule rule : this.rules) {
                BlockState state = rule.tryApply(x, y, z);
                if (state != null) {
                    return state;
                }
            }
            return null;
        }
        if (!coo$prepared) {
            coo$prepare();
        }
        SurfaceRules.SurfaceRule[] entries = coo$entries;
        SurfaceRules.Condition[] tests = coo$biomeTests;
        if (tests == null || coo$owner != Thread.currentThread()) {
            for (SurfaceRules.SurfaceRule rule : entries) {
                BlockState state = rule.tryApply(x, y, z);
                if (state != null) {
                    return state;
                }
            }
            return null;
        }
        byte[] pass = null;
        for (int i = 0; i < entries.length; i++) {
            SurfaceRules.Condition test = tests[i];
            BlockState state;
            if (test == null) {
                state = entries[i].tryApply(x, y, z);
            } else {
                if (pass == null) {
                    pass = coo$passFor(coo$context.coo$biome().get());
                }
                byte known = pass[i];
                if (known == 0) {
                    known = test.test() ? (byte) 1 : (byte) 2;
                    pass[i] = known;
                }
                state = known == 1 ? coo$followups[i].tryApply(x, y, z) : null;
            }
            if (state != null) {
                return state;
            }
        }
        return null;
    }

    @Unique
    private byte[] coo$passFor(Object biome) {
        if (biome == coo$lastBiome && coo$lastPass != null) {
            return coo$lastPass;
        }
        byte[] pass = coo$byBiome.get(biome);
        if (pass == null) {
            pass = new byte[coo$entries.length];
            coo$byBiome.put(biome, pass);
        }
        coo$lastBiome = biome;
        coo$lastPass = pass;
        return pass;
    }

    @Unique
    private void coo$prepare() {
        SurfaceRules.SurfaceRule[] entries = this.rules.toArray(new SurfaceRules.SurfaceRule[0]);
        SurfaceRules.Condition[] tests = new SurfaceRules.Condition[entries.length];
        SurfaceRules.SurfaceRule[] followups = new SurfaceRules.SurfaceRule[entries.length];
        Object context = null;
        int biomeBranches = 0;
        boolean ok = true;
        for (int i = 0; i < entries.length && ok; i++) {
            if (!(entries[i] instanceof SurfaceLazyAccess.Test test)) {
                continue;
            }
            Object condition = test.coo$condition();
            if (condition == null || !COO$BIOME_CONDITION.equals(condition.getClass().getName())) {
                continue;
            }
            Object conditionContext = ((SurfaceLazyAccess) condition).coo$context();
            if (conditionContext == null || context != null && conditionContext != context) {
                ok = false;
                break;
            }
            context = conditionContext;
            tests[i] = (SurfaceRules.Condition) condition;
            followups[i] = (SurfaceRules.SurfaceRule) test.coo$followup();
            biomeBranches++;
        }
        coo$entries = entries;
        if (ok && biomeBranches >= 2 && context instanceof SurfaceLazyAccess.Context c) {
            coo$biomeTests = tests;
            coo$followups = followups;
            coo$context = c;
            coo$byBiome = new IdentityHashMap<>();
        }
        coo$owner = Thread.currentThread();
        coo$prepared = true;
    }
}
