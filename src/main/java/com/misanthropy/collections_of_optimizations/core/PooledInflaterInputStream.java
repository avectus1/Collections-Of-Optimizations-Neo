package com.misanthropy.collections_of_optimizations.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/**
 * An InflaterInputStream that borrows its Inflater from a small per-thread pool and gives it back, reset, on close,
 * instead of allocating zlib's native state for every chunk read and freeing it again. Reads the same bytes: same
 * zlib format, same 512 byte buffer as the default stream.
 */
public final class PooledInflaterInputStream extends InflaterInputStream {
    private static final int KEEP = 4;
    private static final ThreadLocal<ArrayDeque<Inflater>> POOL = ThreadLocal.withInitial(ArrayDeque::new);
    private boolean returned;

    public PooledInflaterInputStream(InputStream in) {
        super(in, take(), 512);
    }

    private static Inflater take() {
        Inflater inflater = POOL.get().pollFirst();
        return inflater != null ? inflater : new Inflater();
    }

    @Override
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (!returned) {
                returned = true;
                ArrayDeque<Inflater> pool = POOL.get();
                if (pool.size() < KEEP) {
                    inf.reset();
                    pool.addFirst(inf);
                } else {
                    inf.end();
                }
            }
        }
    }
}
