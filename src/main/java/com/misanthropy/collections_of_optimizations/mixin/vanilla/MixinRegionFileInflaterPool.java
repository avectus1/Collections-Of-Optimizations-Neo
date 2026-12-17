package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.PooledInflaterInputStream;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.world.level.chunk.storage.RegionFileVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Chunk reads (vanilla and C2ME's storage thread both go through here) reuse their zlib inflaters. */
@Mixin(RegionFileVersion.class)
public abstract class MixinRegionFileInflaterPool {

    @WrapOperation(method = "lambda$static$2", require = 0, at = @At(value = "NEW",
            target = "(Ljava/io/InputStream;)Ljava/util/zip/InflaterInputStream;"))
    private static InflaterInputStream coo$pooledInflater(InputStream in, Operation<InflaterInputStream> original) {
        return CoOConfig.vanillaPoolChunkInflaters ? new PooledInflaterInputStream(in) : original.call(in);
    }
}
