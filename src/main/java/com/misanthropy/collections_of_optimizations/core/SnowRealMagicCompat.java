package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

/** Reflective access to Snow! Real Magic!'s SnowVariant (the plant hidden in a snowy block and its snow layers). */
public final class SnowRealMagicCompat {
    private static final Logger LOGGER = LoggerFactory.getLogger("CoO");
    private static final Class<?> SNOW_VARIANT;
    private static final MethodHandle GET_RAW;
    private static final MethodHandle GET_LAYERS;

    static {
        Class<?> variant = null;
        MethodHandle raw = null;
        MethodHandle layers = null;
        try {
            variant = Class.forName("snownee.snow.block.SnowVariant", false, SnowRealMagicCompat.class.getClassLoader());
            Method getRaw = variant.getMethod("srm$getRaw", BlockState.class, BlockGetter.class, BlockPos.class);
            raw = MethodHandles.publicLookup().unreflect(getRaw);
            Method getLayers = variant.getMethod("srm$layers", BlockState.class, BlockGetter.class, BlockPos.class);
            layers = MethodHandles.publicLookup().unreflect(getLayers);
        } catch (Throwable throwable) {
            LOGGER.warn("[CoO] Snow! Real Magic! SnowVariant not found, Better Combat swing-through-snow fix disabled", throwable);
            variant = null;
            raw = null;
            layers = null;
        }
        SNOW_VARIANT = variant;
        GET_RAW = raw;
        GET_LAYERS = layers;
    }

    private SnowRealMagicCompat() {
    }

    public static BlockState unwrap(BlockState state, BlockGetter level, BlockPos pos) {
        if (GET_RAW == null || !SNOW_VARIANT.isInstance(state.getBlock())) {
            return state;
        }
        try {
            BlockState plant = (BlockState) GET_RAW.invoke(state.getBlock(), state, level, pos);
            return plant != null && !plant.isAir() ? plant : state;
        } catch (Throwable throwable) {
            return state;
        }
    }

    public static int layers(BlockState state, BlockGetter level, BlockPos pos) {
        if (GET_LAYERS == null || !SNOW_VARIANT.isInstance(state.getBlock())) {
            return 0;
        }
        try {
            return (int) GET_LAYERS.invoke(state.getBlock(), state, level, pos);
        } catch (Throwable throwable) {
            return 0;
        }
    }
}
