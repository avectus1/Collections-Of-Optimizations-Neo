package com.misanthropy.collections_of_optimizations.core;

import it.unimi.dsi.fastutil.objects.ObjectLists;
import software.bernie.geckolib.animation.EasingType;
import software.bernie.geckolib.animation.keyframe.Keyframe;
import software.bernie.geckolib.loading.json.typeadapter.BakedAnimationsAdapter;
import software.bernie.geckolib.loading.math.MathValue;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Hands out one shared keyframe for every keyframe of an animation load that is equal to one already made (same
 * length, same start and end values, same easing, no easing arguments). Keyframes are records and never change once
 * made, and GeckoLib already shares the constant values inside them while it loads, so most keyframes of a big pack
 * are exact repeats. Only used while GeckoLib's own load cache is up, and started fresh for every resource reload.
 *
 * Keyframe's own equals only compares hash codes, so two different keyframes whose hashes collide count as equal.
 * Matching goes through {@link Key} instead, which compares every field for real.
 */
public final class GeckoKeyframeShare {
    private static final List<MathValue> NO_ARGS = ObjectLists.emptyList();
    private static volatile Object loadCache;
    private static volatile ConcurrentMap<Key, Keyframe<MathValue>> shared = new ConcurrentHashMap<>();

    private GeckoKeyframeShare() {
    }

    public static Keyframe<MathValue> share(Keyframe<MathValue> made) {
        Object cache = BakedAnimationsAdapter.COMPRESSION_CACHE;
        if (cache == null || !made.easingArgs().isEmpty()) {
            return made;
        }
        ConcurrentMap<Key, Keyframe<MathValue>> map = shared;
        if (cache != loadCache) {
            synchronized (GeckoKeyframeShare.class) {
                if (cache != loadCache) {
                    map = new ConcurrentHashMap<>();
                    shared = map;
                    loadCache = cache;
                }
                map = shared;
            }
        }
        Keyframe<MathValue> lean = new Keyframe<>(made.length(), made.startValue(), made.endValue(), made.easingType(), NO_ARGS);
        Keyframe<MathValue> existing = map.putIfAbsent(new Key(made.length(), made.startValue(), made.endValue(), made.easingType()), lean);
        return existing != null ? existing : lean;
    }

    /** Field-by-field identity of a keyframe without easing arguments. */
    private record Key(double length, MathValue start, MathValue end, EasingType easing) {
    }
}
