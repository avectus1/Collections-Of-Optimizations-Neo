package com.misanthropy.collections_of_optimizations.mixin.byepregen;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.zip.Deflater;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/** Bye Pregen keeps one deflater per saving thread; give it the level from vanilla.chunkSaveCompressionLevel. */
@Pseudo
@Mixin(targets = "com.moepus.byepregen.chunksave.storage.ChunkSavingCompression", remap = false)
public abstract class MixinChunkSavingDeflateLevel {

    @WrapOperation(method = "acquire", require = 0, at = @At(value = "NEW", target = "()Ljava/util/zip/Deflater;"))
    private static Deflater coo$leveledDeflater(Operation<Deflater> original) {
        int level = CoOConfig.vanillaChunkSaveCompressionLevel;
        return level < 0 ? original.call() : new Deflater(level);
    }
}
