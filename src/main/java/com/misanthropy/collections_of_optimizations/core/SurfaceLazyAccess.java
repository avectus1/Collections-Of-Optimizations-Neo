package com.misanthropy.collections_of_optimizations.core;

/** Implemented on SurfaceRules.LazyCondition (see MixinSurfaceLazyConditionAccess). */
public interface SurfaceLazyAccess {
    /** Implemented on SurfaceRules.TestRule. */
    interface Test {
        Object coo$condition();

        Object coo$followup();
    }

    Object coo$context();

    /** Implemented on SurfaceRules.Context. */
    interface Context {
        long coo$lastUpdateXZ();

        long coo$lastUpdateY();

        java.util.function.Supplier<?> coo$biome();
    }
}
