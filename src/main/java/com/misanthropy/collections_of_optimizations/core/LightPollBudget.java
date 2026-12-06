package com.misanthropy.collections_of_optimizations.core;

/**
 * Time budget for the client's queued chunk light setups (see MixinClientLevelLightPollBudget). Each frame gets a
 * little time plus a bit more per waiting chunk; after a few frames in a row run out of time, one frame does its full
 * share so a long backlog cannot pile up.
 */
public final class LightPollBudget {
    private static final long BASE_NANOS = 500_000L;
    private static final long PER_ITEM_NANOS = 25_000L;
    private static final long MAX_NANOS = 6_000_000L;
    private static final int CATCH_UP_FRAMES = 4;

    private static int overruns;

    private LightPollBudget() {
    }

    public static boolean catchUp() {
        return overruns >= CATCH_UP_FRAMES;
    }

    public static long budgetNanos(int pending) {
        return Math.min(MAX_NANOS, BASE_NANOS + PER_ITEM_NANOS * pending);
    }

    public static void finished(boolean overran) {
        overruns = overran ? overruns + 1 : 0;
    }
}
