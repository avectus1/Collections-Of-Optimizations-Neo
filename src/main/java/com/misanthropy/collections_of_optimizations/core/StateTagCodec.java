package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.nbt.EndTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Saving a chunk writes every block state of each section's palette through the record codec (name, then each
 * property value by name), the same few hundred states over and over. A state always encodes to the same tag,
 * so keep the first one and hand out copies. Only NBT encoding with no prefix is cached; decoding and every other
 * format go straight to the block state codec.
 */
public final class StateTagCodec implements Codec<BlockState> {
    private final Codec<BlockState> codec;
    private final ConcurrentHashMap<BlockState, Pair<Tag, Lifecycle>> tags = new ConcurrentHashMap<>();

    public StateTagCodec(Codec<BlockState> codec) {
        this.codec = codec;
    }

    @Override
    public <T> DataResult<Pair<BlockState, T>> decode(DynamicOps<T> ops, T input) {
        return codec.decode(ops, input);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> DataResult<T> encode(BlockState input, DynamicOps<T> ops, T prefix) {
        if (!CoOConfig.vanillaCacheStateTags || ops != NbtOps.INSTANCE || prefix != EndTag.INSTANCE || input == null) {
            return codec.encode(input, ops, prefix);
        }
        Pair<Tag, Lifecycle> known = tags.get(input);
        if (known == null) {
            DataResult<T> result = codec.encode(input, ops, prefix);
            if (result.isError() || result.result().isEmpty()) {
                return result;
            }
            tags.putIfAbsent(input, Pair.of(((Tag) result.result().get()).copy(), result.lifecycle()));
            return result;
        }
        return DataResult.success((T) known.getFirst().copy(), known.getSecond());
    }

    @Override
    public String toString() {
        return "CoO cached " + codec;
    }
}
