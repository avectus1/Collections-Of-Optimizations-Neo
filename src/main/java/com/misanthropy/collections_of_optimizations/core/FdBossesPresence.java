package com.misanthropy.collections_of_optimizations.core;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * How many Qliphoth Awakening boss spawners and Chesed kinetic fields are loaded on the server and on the client,
 * counted as they enter and leave a level. The mod scans for them on every block break, placement, explosion,
 * player collision and client tick, and every one of those scans finds nothing while the count is zero.
 */
public final class FdBossesPresence {
    private static final String SPAWNER_CLASS = "com.finderfeed.fdbosses.content.entities.base.BossSpawnerEntity";
    private static final String KINETIC_FIELD_CLASS = "com.finderfeed.fdbosses.content.entities.chesed_boss.kinetic_field.ChesedKineticFieldEntity";

    private static final AtomicInteger SERVER_SPAWNERS = new AtomicInteger();
    private static final AtomicInteger SERVER_FIELDS = new AtomicInteger();
    private static final AtomicInteger CLIENT_SPAWNERS = new AtomicInteger();
    private static final AtomicInteger CLIENT_FIELDS = new AtomicInteger();

    private static volatile boolean resolved;
    private static Class<?> spawner;
    private static Class<?> field;

    private FdBossesPresence() {
    }

    private static void resolve() {
        if (!resolved) {
            spawner = load(SPAWNER_CLASS);
            field = load(KINETIC_FIELD_CLASS);
            resolved = true;
        }
    }

    private static Class<?> load(String name) {
        try {
            return Class.forName(name, false, FdBossesPresence.class.getClassLoader());
        } catch (Throwable throwable) {
            return null;
        }
    }

    public static void added(Object entity, boolean client) {
        resolve();
        if (spawner != null && spawner.isInstance(entity)) {
            (client ? CLIENT_SPAWNERS : SERVER_SPAWNERS).incrementAndGet();
        }
        if (field != null && field.isInstance(entity)) {
            (client ? CLIENT_FIELDS : SERVER_FIELDS).incrementAndGet();
        }
    }

    public static void removed(Object entity, boolean client) {
        resolve();
        if (spawner != null && spawner.isInstance(entity)) {
            (client ? CLIENT_SPAWNERS : SERVER_SPAWNERS).updateAndGet(n -> n > 0 ? n - 1 : 0);
        }
        if (field != null && field.isInstance(entity)) {
            (client ? CLIENT_FIELDS : SERVER_FIELDS).updateAndGet(n -> n > 0 ? n - 1 : 0);
        }
    }

    /** True only when the classes were found and none is loaded, so a lookup failure never skips a scan. */
    public static boolean noServerSpawners() {
        resolve();
        return spawner != null && SERVER_SPAWNERS.get() == 0;
    }

    public static boolean noClientSpawners() {
        resolve();
        return spawner != null && CLIENT_SPAWNERS.get() == 0;
    }

    public static boolean noKineticFields(boolean client) {
        resolve();
        return field != null && (client ? CLIENT_FIELDS : SERVER_FIELDS).get() == 0;
    }
}
