package com.misanthropy.collections_of_optimizations.core;

/** Implemented on SurfaceRules.LazyCondition (see MixinSurfaceLazyConditionAccess). */
public interface SurfaceLazyAccess {
    Object coo$context();

    /** Implemented on SurfaceRules.Context. */
    interface Context {
        long coo$lastUpdateXZ();

        long coo$lastUpdateY();
    }
}
