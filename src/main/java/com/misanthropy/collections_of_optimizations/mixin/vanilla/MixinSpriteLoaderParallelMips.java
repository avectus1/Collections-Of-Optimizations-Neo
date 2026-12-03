package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ParallelMips;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * Vanilla builds the mipmaps of a whole atlas in one task, one sprite after another, while the loading screen waits.
 * Split that work into tasks of 32 sprites on the same executor. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = SpriteLoader.class, remap = false)
public abstract class MixinSpriteLoaderParallelMips {

    @Unique
    private CompletableFuture<Void> coo$deferred;

    @Unique
    private Executor coo$executor;

    @WrapOperation(method = "stitch", require = 0, at = @At(value = "INVOKE",
            target = "Ljava/util/concurrent/CompletableFuture;runAsync(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"))
    private CompletableFuture<Void> coo$deferMipmaps(Runnable task, Executor executor, Operation<CompletableFuture<Void>> original) {
        if (!CoOConfig.vanillaParallelMipmaps || executor == null) {
            return original.call(task, executor);
        }
        this.coo$executor = executor;
        this.coo$deferred = CompletableFuture.completedFuture(null);
        return this.coo$deferred;
    }

    @WrapOperation(method = "stitch", require = 0, at = @At(value = "NEW",
            target = "Lnet/minecraft/client/renderer/texture/SpriteLoader$Preparations;"))
    private SpriteLoader.Preparations coo$generateMipmaps(int width, int height, int mipLevel, TextureAtlasSprite missing,
                                                         Map<ResourceLocation, TextureAtlasSprite> regions,
                                                         CompletableFuture<Void> readyForUpload,
                                                         Operation<SpriteLoader.Preparations> original) {
        CompletableFuture<Void> ready = readyForUpload;
        if (readyForUpload == this.coo$deferred && this.coo$executor != null) {
            ready = ParallelMips.generate(regions, mipLevel, this.coo$executor);
        }
        this.coo$deferred = null;
        this.coo$executor = null;
        return original.call(width, height, mipLevel, missing, regions, ready);
    }
}
