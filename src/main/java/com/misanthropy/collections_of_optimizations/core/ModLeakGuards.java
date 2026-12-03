package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

/**
 * Static maps in other mods that hold on to whole worlds after the server stops. In singleplayer every
 * world you open and leave stays in memory until the game is closed. Empty them when the server stops.
 */
public final class ModLeakGuards {
    private ModLeakGuards() {
    }

    public static void register() {
        boolean alexsMobs = ModList.get().isLoaded("alexsmobs");
        NeoForge.EVENT_BUS.addListener(ServerStoppedEvent.class, e -> {
            if (alexsMobs && CoOConfig.alexsmobsLeakGuard) {
                clearStaticMap("com.github.alexthe666.alexsmobs.event.ServerEvents", "BEACHED_CACHALOT_WHALE_SPAWNER_MAP");
                clearStaticMap("com.github.alexthe666.alexsmobs.world.AMWorldData", "dataMap");
            }
            BmdBlockCacheState.clear();
        });
    }

    /**
     * Looked up by name instead of through mixin accessors: the different Alex's Mobs ports for 1.21.1 do not all
     * have these maps (Alex's Mobs (Unofficial Port) has no whale spawner map), and a missing accessor target
     * crashes the game on start. A map that is not there simply is not cleared.
     */
    private static void clearStaticMap(String owner, String field) {
        try {
            java.lang.reflect.Field f = Class.forName(owner, false, ModLeakGuards.class.getClassLoader()).getDeclaredField(field);
            if (java.lang.reflect.Modifier.isStatic(f.getModifiers()) && java.util.Map.class.isAssignableFrom(f.getType())) {
                f.setAccessible(true);
                java.util.Map<?, ?> map = (java.util.Map<?, ?>) f.get(null);
                if (map != null) {
                    map.clear();
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
