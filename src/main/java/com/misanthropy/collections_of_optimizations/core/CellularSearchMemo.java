package com.misanthropy.collections_of_optimizations.core;

/** The last cellular search of one thread (see MixinSpelunkeryCellularShared). */
public final class CellularSearchMemo {
    public static final ThreadLocal<CellularSearchMemo> LAST = ThreadLocal.withInitial(CellularSearchMemo::new);

    public boolean valid;
    public int seed;
    public double x;
    public double y;
    public double z;
    public float jitter;
    public int closestHash;
    public float distance0;
    public float distance1;
}
