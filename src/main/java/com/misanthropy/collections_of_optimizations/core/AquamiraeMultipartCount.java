package com.misanthropy.collections_of_optimizations.core;

import dev.obscuria.aquamirae.api.common.entity.MultipartEntity;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Counts Aquamirae multipart entities (Shellbacks) tracked on either side. While there are none, the
 * Level.getEntities hook has nothing to add and can skip its per-entity wrapper entirely. Counted from the levels'
 * tracking start and end, which always come in pairs (the join and leave events don't: an entity whose chunk goes
 * out of range and comes back leaves once and doesn't join again, which made the old count drop to zero with a
 * Shellback still there).
 */
public final class AquamiraeMultipartCount {
    private static final AtomicInteger LOADED = new AtomicInteger();

    private AquamiraeMultipartCount() {
    }

    public static boolean any() {
        return LOADED.get() > 0;
    }

    public static void tracked(Object entity) {
        if (entity instanceof MultipartEntity) {
            LOADED.incrementAndGet();
        }
    }

    public static void untracked(Object entity) {
        if (entity instanceof MultipartEntity && LOADED.decrementAndGet() < 0) {
            LOADED.set(0);
        }
    }

    /** Kept for the mod constructor; counting now happens in the tracking mixins. */
    public static void register() {
    }
}
