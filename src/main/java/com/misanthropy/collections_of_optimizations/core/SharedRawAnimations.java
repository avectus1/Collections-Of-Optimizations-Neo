package com.misanthropy.collections_of_optimizations.core;

import java.util.concurrent.ConcurrentHashMap;
import software.bernie.geckolib.animation.RawAnimation;

/** One finished begin().thenLoop(name) / begin().thenPlay(name) per name, for mods that build them every frame. */
public final class SharedRawAnimations {
    /** Handed out by begin(); never added to, only recognised by the thenLoop/thenPlay redirects. */
    public static final RawAnimation BUILDER = RawAnimation.begin();
    private static final ConcurrentHashMap<String, RawAnimation> LOOPS = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, RawAnimation> PLAYS = new ConcurrentHashMap<>();

    private SharedRawAnimations() {
    }

    public static RawAnimation loop(String name) {
        if (name == null) return RawAnimation.begin().thenLoop(null);
        RawAnimation cached = LOOPS.get(name);
        if (cached == null) {
            cached = RawAnimation.begin().thenLoop(name);
            LOOPS.put(name, cached);
        }
        return cached;
    }

    public static RawAnimation play(String name) {
        if (name == null) return RawAnimation.begin().thenPlay(null);
        RawAnimation cached = PLAYS.get(name);
        if (cached == null) {
            cached = RawAnimation.begin().thenPlay(name);
            PLAYS.put(name, cached);
        }
        return cached;
    }
}
