package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Strongholds (and mod structure sets that use concentric rings) make the first chunk asked whether it holds one wait
 * for the whole ring list, several seconds of a world generation thread on a new world. Each ring position starts from
 * a guess that the biome search moves by at most seven chunks, so a chunk far from every guess is answered "no" at
 * once and a chunk near a guess only waits for those positions. The first answers after the list is ready are checked
 * against it; if one ever differs, early answers switch off for good and say so in the log.
 * Ported from Collections of Optimizations 6.0.12.
 */
public final class RingEarlyAnswer {
    private static final Logger LOGGER = LogManager.getLogger("collections_of_optimizations");
    /** Biome search radius is 112 blocks = 7 chunks, plus one for rounding. */
    private static final int REACH = 8;
    private static final int AUDITS = 64;
    private static volatile boolean broken;

    /** Implemented on ChunkGeneratorStructureState. */
    public interface Source {
        RingEarlyAnswer coo$ringEarly(ConcentricRingsStructurePlacement placement);
    }

    private final int[] guesses;
    private final List<CompletableFuture<ChunkPos>> positions;
    private final CompletableFuture<List<ChunkPos>> all;
    private final AtomicInteger audits = new AtomicInteger(AUDITS);

    private RingEarlyAnswer(int[] guesses, List<CompletableFuture<ChunkPos>> positions, CompletableFuture<List<ChunkPos>> all) {
        this.guesses = guesses;
        this.positions = positions;
        this.all = all;
    }

    public static boolean enabled() {
        return CoOConfig.vanillaRingEarlyAnswer && !broken;
    }

    /** Repeats vanilla's ring guesses (ChunkGeneratorStructureState#generateRingPositions), same random calls in the same order. */
    public static RingEarlyAnswer create(ConcentricRingsStructurePlacement placement, long seed,
                                         List<CompletableFuture<ChunkPos>> positions, CompletableFuture<List<ChunkPos>> all) {
        int distance = placement.distance();
        int count = placement.count();
        int spread = placement.spread();
        if (count != positions.size()) {
            return null;
        }
        int[] guesses = new int[count * 2];
        RandomSource random = RandomSource.create();
        random.setSeed(seed);
        double angle = random.nextDouble() * Math.PI * 2.0;
        int inRing = 0;
        int ring = 0;
        for (int i = 0; i < count; i++) {
            double radius = (double) (4 * distance + distance * ring * 6) + (random.nextDouble() - 0.5) * (double) distance * 2.5;
            guesses[i * 2] = (int) Math.round(Math.cos(angle) * radius);
            guesses[i * 2 + 1] = (int) Math.round(Math.sin(angle) * radius);
            random.fork();
            angle += (Math.PI * 2) / (double) spread;
            if (++inRing == spread) {
                ring++;
                inRing = 0;
                spread += 2 * spread / (ring + 1);
                spread = Math.min(spread, count - i);
                angle += random.nextDouble() * Math.PI * 2.0;
            }
        }
        RingEarlyAnswer answer = new RingEarlyAnswer(guesses, positions, all);
        all.whenComplete((list, error) -> {
            if (list != null) {
                answer.checkReach(list);
            }
        });
        return answer;
    }

    public boolean done() {
        return this.all.isDone();
    }

    /** Same answer as {@code list.contains(new ChunkPos(x, z))}, waiting only for the positions whose guess is near. */
    public boolean contains(int x, int z) {
        int[] g = this.guesses;
        for (int i = 0; i < g.length; i += 2) {
            if (Math.abs(g[i] - x) <= REACH && Math.abs(g[i + 1] - z) <= REACH) {
                ChunkPos pos = this.positions.get(i >> 1).join();
                if (pos.x == x && pos.z == z) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Once the full list is ready, compare a few answers with it. */
    public void audit(int x, int z) {
        if (this.audits.get() <= 0 || this.audits.getAndDecrement() <= 0 || this.all.isCompletedExceptionally()) {
            return;
        }
        boolean real = this.all.join().contains(new ChunkPos(x, z));
        if (real != this.contains(x, z)) {
            fail("answer for chunk " + x + ", " + z + " differed from the full ring list");
        }
    }

    private void checkReach(List<ChunkPos> list) {
        for (int i = 0; i < list.size() && i * 2 + 1 < this.guesses.length; i++) {
            ChunkPos pos = list.get(i);
            if (Math.abs(this.guesses[i * 2] - pos.x) > REACH || Math.abs(this.guesses[i * 2 + 1] - pos.z) > REACH) {
                fail("ring position " + i + " landed further from its guess than expected");
                return;
            }
        }
    }

    private static void fail(String why) {
        broken = true;
        LOGGER.error("Ring early answers switched off: {}", why);
    }
}
