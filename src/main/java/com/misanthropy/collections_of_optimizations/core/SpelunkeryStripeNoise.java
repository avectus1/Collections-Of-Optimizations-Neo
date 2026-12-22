package com.misanthropy.collections_of_optimizations.core;

import java.util.Arrays;

/**
 * Stone stripe noise for one chunk column, shared by every stone stripe feature placed in it.
 *
 * Each stripe feature (Spelunkery places about nine per chunk: stone, deepslate, dirt, clay, ice, salt, ocean...)
 * builds the same three noise generators with the same fixed seed and settings, warps each block position and reads
 * the same two cellular values there. Those values only depend on the block position, so the first feature to reach
 * a block stores them here and the others read them back. One column per thread; moving to another chunk starts over.
 */
public final class SpelunkeryStripeNoise {
    private static final ThreadLocal<SpelunkeryStripeNoise> LOCAL = ThreadLocal.withInitial(SpelunkeryStripeNoise::new);

    private int chunkX = Integer.MIN_VALUE;
    private int chunkZ = Integer.MIN_VALUE;
    private int minY;
    private int height;
    private float[] cell = new float[0];
    private float[] buffer = new float[0];

    /** Index of the block whose values the next two reads return, or -1 when they must be computed. */
    public int current = -1;
    public float currentCell;
    public float currentBuffer;

    private java.lang.ref.WeakReference<Object> heightChunk = new java.lang.ref.WeakReference<>(null);
    private int heightX = Integer.MIN_VALUE;
    private int heightZ = Integer.MIN_VALUE;
    private int heightValue;

    /** Surface height of one column, read once while a feature walks up that column. */
    public int surface(net.minecraft.world.level.chunk.ChunkAccess chunk, int x, int z) {
        if (chunk != heightChunk.get()) {
            heightChunk = new java.lang.ref.WeakReference<>(chunk);
            heightX = Integer.MIN_VALUE;
        }
        if (x != heightX || z != heightZ) {
            heightValue = chunk.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE_WG, x, z);
            heightX = x;
            heightZ = z;
        }
        return heightValue;
    }

    /** Forget the remembered column height (a feature may have changed the column since). */
    public void forgetSurface() {
        heightChunk = new java.lang.ref.WeakReference<>(null);
    }

    /** Weak, so a chunk (and its world) left here after a world is closed can still be freed. */
    private java.lang.ref.WeakReference<Object> biomeChunk = new java.lang.ref.WeakReference<>(null);
    private int biomeMinQuart;
    private int biomeQuarts;
    @SuppressWarnings("unchecked")
    private net.minecraft.core.Holder<net.minecraft.world.level.biome.Biome>[] biomes = new net.minecraft.core.Holder[0];

    /** The chunk's biome at a biome cell, read from the chunk once per chunk and cell. */
    @SuppressWarnings("unchecked")
    public net.minecraft.core.Holder<net.minecraft.world.level.biome.Biome> biome(net.minecraft.world.level.chunk.ChunkAccess chunk, int qx, int qy, int qz) {
        if (chunk != biomeChunk.get()) {
            biomeMinQuart = net.minecraft.core.QuartPos.fromBlock(chunk.getMinBuildHeight());
            biomeQuarts = net.minecraft.core.QuartPos.fromBlock(chunk.getHeight());
            int size = 16 * biomeQuarts;
            if (biomes.length < size) {
                biomes = new net.minecraft.core.Holder[size];
            } else {
                Arrays.fill(biomes, 0, size, null);
            }
            biomeChunk = new java.lang.ref.WeakReference<>(chunk);
        }
        int ry = qy - biomeMinQuart;
        net.minecraft.world.level.ChunkPos pos = chunk.getPos();
        int lx = qx - (pos.x << 2), lz = qz - (pos.z << 2);
        if (ry < 0 || ry >= biomeQuarts || lx < 0 || lx > 3 || lz < 0 || lz > 3) {
            return chunk.getNoiseBiome(qx, qy, qz);
        }
        int slot = (ry << 4) | (lz << 2) | lx;
        net.minecraft.core.Holder<net.minecraft.world.level.biome.Biome> biome = biomes[slot];
        if (biome == null) {
            biome = chunk.getNoiseBiome(qx, qy, qz);
            biomes[slot] = biome;
        }
        return biome;
    }

    /** Called when a chunk's biomes may have been filled in since they were read. */
    public void forgetBiomes() {
        biomeChunk = new java.lang.ref.WeakReference<>(null);
    }

    public static SpelunkeryStripeNoise get() {
        return LOCAL.get();
    }

    /** Slot for a block, or -1 if it falls outside the column this cache can hold. */
    public int slot(int x, int y, int z, int columnMinY, int columnHeight) {
        int cx = x >> 4, cz = z >> 4;
        if (cx != chunkX || cz != chunkZ || columnMinY != minY || columnHeight != height) {
            int size = 256 * columnHeight;
            if (cell.length < size) {
                cell = new float[size];
                buffer = new float[size];
            }
            Arrays.fill(cell, 0, size, Float.NaN);
            chunkX = cx;
            chunkZ = cz;
            minY = columnMinY;
            height = columnHeight;
        }
        int ry = y - minY;
        if (ry < 0 || ry >= height) {
            return -1;
        }
        return (ry << 8) | ((z & 15) << 4) | (x & 15);
    }

    public boolean has(int slot) {
        return !Float.isNaN(cell[slot]);
    }

    public float cell(int slot) {
        return cell[slot];
    }

    public float buffer(int slot) {
        return buffer[slot];
    }

    public void put(int slot, float cellValue, float bufferValue) {
        // A cell value of NaN can't come out of the noise; if it ever did, it would just be computed again.
        cell[slot] = cellValue;
        buffer[slot] = bufferValue;
    }
}
