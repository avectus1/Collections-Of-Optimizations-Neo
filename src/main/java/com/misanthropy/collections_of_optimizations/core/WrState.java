package com.misanthropy.collections_of_optimizations.core;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * How many Withers are loaded on the server and on the client right now, counted when a Wither enters or leaves a
 * level. Wither Reincarnated scans for Withers every tick (mobs fleeing them, the boss music, the glow it draws)
 * and every one of those scans finds nothing while this is zero.
 */
public final class WrState {
    private static final AtomicInteger SERVER = new AtomicInteger();
    private static final AtomicInteger CLIENT = new AtomicInteger();

    private WrState() {
    }

    public static void added(boolean client) {
        (client ? CLIENT : SERVER).incrementAndGet();
    }

    public static void removed(boolean client) {
        AtomicInteger count = client ? CLIENT : SERVER;
        count.updateAndGet(n -> n > 0 ? n - 1 : 0);
    }

    public static boolean anyOnServer() {
        return SERVER.get() > 0;
    }

    public static boolean anyOnClient() {
        return CLIENT.get() > 0;
    }
}
