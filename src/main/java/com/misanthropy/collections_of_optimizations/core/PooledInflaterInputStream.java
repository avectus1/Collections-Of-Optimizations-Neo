package com.misanthropy.collections_of_optimizations.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/**
 * An InflaterInputStream that borrows its Inflater from a small shared pool and gives it back, reset, on close,
 * instead of allocating zlib's native state for every chunk read and freeing it again. Reads the same bytes: same
 * zlib format, same 512 byte buffer as the default stream. The pool is shared between threads because C2ME opens
 * the stream on its storage threads and closes it on its workers (a per-thread pool never got anything back).
 */
public final class PooledInflaterInputStream extends InflaterInputStream {
    private static final java.util.concurrent.ArrayBlockingQueue<Inflater> POOL = new java.util.concurrent.ArrayBlockingQueue<>(64);
    private boolean returned;

    public PooledInflaterInputStream(InputStream in) {
        super(in, take(), 512);
    }

    private static Inflater take() {
        Inflater inflater = POOL.poll();
        return inflater != null ? inflater : new Inflater();
    }

    @Override
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (!returned) {
                returned = true;
                inf.reset();
                if (!POOL.offer(inf)) {
                    inf.end();
                }
            }
        }
    }
}
