package com.misanthropy.collections_of_optimizations.core;

/**
 * Per living entity: whether the last Utheric infection sync The Undergarden sent for it carried "no infection".
 * Added to LivingEntity by a mixin that is only applied when The Undergarden is installed.
 */
public interface UgInfectionSyncState {
    boolean coo$ugSentClean();

    void coo$ugSetSentClean(boolean clean);
}
