package com.misanthropy.collections_of_optimizations.core;

import java.util.concurrent.atomic.AtomicInteger;

/** Bumped whenever a chunk starts or stops ticking block entities, so parked block entities know when to look again. */
public final class TickingChanges {
    public static final AtomicInteger VERSION = new AtomicInteger();
    /** Set once the ticking tracker patch has run, so VERSION is known to follow every change. */
    public static volatile boolean tracked;

    private TickingChanges() {
    }
}
