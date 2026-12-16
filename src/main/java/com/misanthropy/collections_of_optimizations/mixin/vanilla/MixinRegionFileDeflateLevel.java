package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.LeveledDeflaterOutputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import net.minecraft.world.level.chunk.storage.RegionFileVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Chunks are saved with zlib at its default level (6). A lower level writes the same format (any zlib reader opens
 * it) faster, at the cost of somewhat bigger region files. Only used when vanilla.chunkSaveCompressionLevel is set.
 */
@Mixin(RegionFileVersion.class)
public abstract class MixinRegionFileDeflateLevel {

    @WrapOperation(method = "lambda$static$3", require = 0, at = @At(value = "NEW",
            target = "(Ljava/io/OutputStream;)Ljava/util/zip/DeflaterOutputStream;"))
    private static DeflaterOutputStream coo$leveledDeflate(OutputStream out, Operation<DeflaterOutputStream> original) {
        int level = CoOConfig.vanillaChunkSaveCompressionLevel;
        return level < 0 ? original.call(out) : new LeveledDeflaterOutputStream(out, level);
    }
}
