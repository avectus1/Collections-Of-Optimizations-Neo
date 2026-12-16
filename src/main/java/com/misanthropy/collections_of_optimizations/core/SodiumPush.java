package com.misanthropy.collections_of_optimizations.core;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import org.lwjgl.system.MemoryStack;

/** The Sodium side of MeshReuse, only loaded with Sodium installed. */
final class SodiumPush {
    private SodiumPush() {
    }

    static MeshReuse.Sink newSink() {
        return new WriterSink();
    }

    static boolean push(VertexConsumer consumer, MemoryStack stack, long pointer, int count, VertexFormat format) {
        VertexBufferWriter writer = VertexBufferWriter.tryOf(consumer);
        if (writer == null) {
            return false;
        }
        writer.sodium$push(stack, pointer, count, format);
        return true;
    }

    private static final class WriterSink extends MeshReuse.Sink implements VertexBufferWriter {
        @Override
        public void sodium$push(MemoryStack stack, long pointer, int count, VertexFormat format) {
            MeshReuse.Cache c = cache;
            if (c != null) {
                c.push(id, pointer, count, format);
            }
            VertexBufferWriter.of(delegate).sodium$push(stack, pointer, count, format);
        }

        @Override
        public boolean sodium$canUseIntrinsics() {
            return delegate instanceof VertexBufferWriter writer && writer.sodium$canUseIntrinsics();
        }

        @Override
        public boolean sodium$canUseIntrinsics(VertexFormat format) {
            return delegate instanceof VertexBufferWriter writer && writer.sodium$canUseIntrinsics(format);
        }
    }
}
