package com.misanthropy.collections_of_optimizations.core;

import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Citadel puts the surface rules mods register with it (Alex's Caves: one "if biome is X" rule per cave biome) in
 * front of the overworld's own, so every block of every chunk first runs through each of those biome tests. When
 * every registered rule is a plain biome test, this looks the block's biome up once and runs only the rules for that
 * biome, in their order, then the overworld's rules: the same result as Citadel's sequence.
 */
public final class BiomeDispatchSurfaceRule implements SurfaceRules.RuleSource {
    private static final Logger LOGGER = LoggerFactory.getLogger("CoO");
    private static final boolean VERIFY = System.getenv("COO_VERIFY_CITADEL_RULES") != null;
    private static final AtomicLong CHECKED = new AtomicLong();
    private static final AtomicLong DIFFERENT = new AtomicLong();

    private final List<SurfaceRules.RuleSource> thenRules;
    private final Map<ResourceKey<Biome>, int[]> byBiome;
    private final SurfaceRules.RuleSource prev;
    private final SurfaceRules.RuleSource sequence;

    private BiomeDispatchSurfaceRule(List<SurfaceRules.RuleSource> thenRules, Map<ResourceKey<Biome>, int[]> byBiome, SurfaceRules.RuleSource prev, SurfaceRules.RuleSource sequence) {
        this.thenRules = thenRules;
        this.byBiome = byBiome;
        this.prev = prev;
        this.sequence = sequence;
    }

    /** The dispatching rule for Citadel's merge, or null when a registered rule is anything but a biome test. */
    @Nullable
    public static SurfaceRules.RuleSource of(SurfaceRules.RuleSource prev, List<SurfaceRules.RuleSource> toMerge, SurfaceRules.RuleSource sequence) {
        if (toMerge.isEmpty()) {
            return null;
        }
        List<SurfaceRules.RuleSource> thenRules = new ArrayList<>(toMerge.size());
        Map<ResourceKey<Biome>, List<Integer>> lists = new HashMap<>();
        for (int i = 0; i < toMerge.size(); i++) {
            if (!(toMerge.get(i) instanceof SurfaceRules.TestRuleSource test) || !(test.ifTrue() instanceof SurfaceRules.BiomeConditionSource biomes)) {
                return null;
            }
            thenRules.add(test.thenRun());
            for (ResourceKey<Biome> key : biomes.biomes) {
                List<Integer> list = lists.computeIfAbsent(key, k -> new ArrayList<>());
                if (list.isEmpty() || list.get(list.size() - 1) != i) {
                    list.add(i);
                }
            }
        }
        Map<ResourceKey<Biome>, int[]> byBiome = new HashMap<>();
        lists.forEach((key, list) -> byBiome.put(key, list.stream().mapToInt(Integer::intValue).toArray()));
        return new BiomeDispatchSurfaceRule(List.copyOf(thenRules), Map.copyOf(byBiome), prev, sequence);
    }

    @Override
    public KeyDispatchDataCodec<? extends SurfaceRules.RuleSource> codec() {
        // Never written anywhere; Citadel builds its merge at generation time only.
        return KeyDispatchDataCodec.of(MapCodec.unit(this));
    }

    @Override
    public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context) {
        SurfaceRules.SurfaceRule[] then = new SurfaceRules.SurfaceRule[this.thenRules.size()];
        for (int i = 0; i < then.length; i++) {
            then[i] = this.thenRules.get(i).apply(context);
        }
        SurfaceRules.SurfaceRule base = this.prev.apply(context);
        Map<ResourceKey<Biome>, int[]> byBiome = this.byBiome;
        SurfaceRules.SurfaceRule fast = (x, y, z) -> {
            Holder<Biome> biome = context.biome.get();
            // A biome condition only ever matches a registered biome (Holder.Reference).
            if (biome instanceof Holder.Reference<Biome> reference) {
                int[] rules = byBiome.get(reference.key());
                if (rules != null) {
                    for (int rule : rules) {
                        BlockState state = then[rule].tryApply(x, y, z);
                        if (state != null) {
                            return state;
                        }
                    }
                }
            }
            return base.tryApply(x, y, z);
        };
        if (!VERIFY) {
            return fast;
        }
        SurfaceRules.SurfaceRule original = this.sequence.apply(context);
        return (x, y, z) -> {
            BlockState expected = original.tryApply(x, y, z);
            BlockState got = fast.tryApply(x, y, z);
            long n = CHECKED.incrementAndGet();
            if (expected != got && DIFFERENT.incrementAndGet() < 10) {
                LOGGER.warn("citadel surface dispatch differs at {} {} {}: {} vs {}", x, y, z, expected, got);
            }
            if ((n & ((1 << 22) - 1)) == 0) {
                LOGGER.info("citadel surface dispatch verify: {} checked, {} different", n, DIFFERENT.get());
            }
            return expected;
        };
    }
}
