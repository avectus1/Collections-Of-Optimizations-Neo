package com.misanthropy.collections_of_optimizations.core;

/** The renderer the dispatcher last returned for an entity, and the renderer map it came from. */
public interface EntityRendererSlot {
    Object coo$cachedRenderer();

    Object coo$cachedRendererMap();

    void coo$cacheRenderer(Object renderer, Object map);
}
