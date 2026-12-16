package com.misanthropy.collections_of_optimizations.core;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/** A DeflaterOutputStream with a chosen zlib level that frees its own deflater on close, like the default one does. */
public final class LeveledDeflaterOutputStream extends DeflaterOutputStream {
    private boolean ended;

    public LeveledDeflaterOutputStream(OutputStream out, int level) {
        super(out, new Deflater(level));
    }

    @Override
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (!ended) {
                ended = true;
                def.end();
            }
        }
    }
}
