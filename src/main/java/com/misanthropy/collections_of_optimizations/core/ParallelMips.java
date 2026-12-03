package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * Builds the mipmaps of an atlas' sprites in several tasks instead of one. Every sprite owns its own pixel data,
 * so sprites can be done in any order and on any thread; the result is the same images.
 */
public final class ParallelMips {
    private static final int CHUNK = 32;
    private static final int MIN_SPRITES = 64;

    private ParallelMips() {
    }

    public static CompletableFuture<Void> generate(Map<ResourceLocation, TextureAtlasSprite> sprites, int mipLevel, Executor executor) {
        TextureAtlasSprite[] all = sprites.values().toArray(new TextureAtlasSprite[0]);
        int chunk = all.length < MIN_SPRITES ? Math.max(all.length, 1) : CHUNK;
        CompletableFuture<?>[] tasks = new CompletableFuture<?>[(all.length + chunk - 1) / chunk];
        for (int t = 0; t < tasks.length; t++) {
            int from = t * chunk;
            int to = Math.min(all.length, from + chunk);
            tasks[t] = CompletableFuture.runAsync(() -> {
                for (int i = from; i < to; i++) {
                    all[i].contents().increaseMipLevel(mipLevel);
                }
            }, executor);
        }
        return CompletableFuture.allOf(tasks);
    }
}
