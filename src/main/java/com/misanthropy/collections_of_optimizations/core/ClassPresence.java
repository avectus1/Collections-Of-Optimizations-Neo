package com.misanthropy.collections_of_optimizations.core;

import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import net.neoforged.neoforge.entity.PartEntity;

/**
 * Per server level: how many tracked entities of each class it holds (the ones a level entity search can find), so a
 * goal searching for a class can tell when the whole level has none of it. Server thread only.
 */
public final class ClassPresence {
    public static final boolean VERIFY = System.getenv("COO_VERIFY_PRESENCE") != null;
    private static final java.util.concurrent.atomic.AtomicLong CHECKED = new java.util.concurrent.atomic.AtomicLong();
    private static final java.util.concurrent.atomic.AtomicLong WRONG = new java.util.concurrent.atomic.AtomicLong();

    /** Verify mode: the search ran anyway; it should have found nothing. */
    public static void verify(Class<?> searched, Object found) {
        long n = CHECKED.incrementAndGet();
        if (found != null && WRONG.incrementAndGet() < 10) {
            org.slf4j.LoggerFactory.getLogger("CoO").warn("class presence said no {} but the search found {} (level {})", searched.getName(), found,
                    found instanceof net.minecraft.world.entity.Entity e && e.level() instanceof Holder h ? h.coo$classPresence().debug(e.getClass()) : "?");
        }
        if ((n & 1023) == 0) {
            org.slf4j.LoggerFactory.getLogger("CoO").info("class presence verify: {} skipped searches checked, {} wrong", n, WRONG.get());
        }
    }

    private final Reference2IntOpenHashMap<Class<?>> counts = new Reference2IntOpenHashMap<>();
    /** Bumped whenever a class appears in or disappears from the level. */
    private int version = 1;
    /** Per searched class: answer bit 0, version above it. */
    private final Reference2LongOpenHashMap<Class<?>> answers = new Reference2LongOpenHashMap<>();

    public interface Holder {
        ClassPresence coo$classPresence();
    }

    public String debug(Class<?> type) {
        return "count=" + this.counts.getInt(type) + " version=" + this.version + " classes=" + this.counts.size();
    }

    public void added(Class<?> type) {

        if (this.counts.addTo(type, 1) == 0) {
            this.version++;
        }
    }

    public void removed(Class<?> type) {
        int before = this.counts.addTo(type, -1);
        if (before <= 1) {
            this.counts.removeInt(type);
            this.version++;
        }
    }

    /** True when the level surely holds no entity that is an instance of the searched class. */
    public boolean none(Class<?> searched) {
        if (searched == null || PartEntity.class.isAssignableFrom(searched) || searched.isAssignableFrom(PartEntity.class)) {
            // NeoForge multipart pieces are found by searches without being tracked on their own.
            return false;
        }
        long cached = this.answers.getOrDefault(searched, 0L);
        if (cached != 0L && (int) (cached >>> 1) == this.version) {
            return (cached & 1L) != 0L;
        }
        boolean none = true;
        for (Reference2IntMap.Entry<Class<?>> entry : this.counts.reference2IntEntrySet()) {
            if (entry.getIntValue() > 0 && searched.isAssignableFrom(entry.getKey())) {
                none = false;
                break;
            }
        }
        this.answers.put(searched, ((long) this.version << 1) | (none ? 1L : 0L));
        return none;
    }
}
