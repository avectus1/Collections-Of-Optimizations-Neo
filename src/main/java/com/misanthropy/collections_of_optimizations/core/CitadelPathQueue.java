package com.misanthropy.collections_of_optimizations.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/** Shared limit for Citadel's (and Citadel UP's) pathfinding job queue. */
public final class CitadelPathQueue {
    public static final int CAPACITY = 256;

    private CitadelPathQueue() {
    }

    public static boolean full(ExecutorService executor) {
        return executor instanceof ThreadPoolExecutor pool && pool.getQueue().remainingCapacity() == 0;
    }
}
