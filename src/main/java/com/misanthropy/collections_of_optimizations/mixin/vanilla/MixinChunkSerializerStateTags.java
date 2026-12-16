package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.misanthropy.collections_of_optimizations.core.StateTagCodec;
import com.mojang.serialization.Codec;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Chunk saving encodes each palette entry through the block state codec; see {@link StateTagCodec}. */
@Mixin(ChunkSerializer.class)
public abstract class MixinChunkSerializerStateTags {

    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "FIELD",
            target = "Lnet/minecraft/world/level/block/state/BlockState;CODEC:Lcom/mojang/serialization/Codec;"))
    private static Codec<BlockState> coo$cacheStateTags(Codec<BlockState> codec) {
        return new StateTagCodec(codec);
    }
}
