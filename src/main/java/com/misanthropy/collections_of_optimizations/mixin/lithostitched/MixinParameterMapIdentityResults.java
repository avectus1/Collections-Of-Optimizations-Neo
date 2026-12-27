package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.level.levelgen.DensityFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.function.Function;

/**
 * Lithostitched's biome injectors share the density values of one biome lookup through a HashMap keyed by the
 * density function. Hashing a density function walks its whole tree (noise tables included) on every lookup.
 * Key the same values by instance instead: a function that happens to equal another one is just sampled again,
 * which gives the same number.
 */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.impl.worldgen.biomeinjector.internal.ParameterMap", remap = false)
public abstract class MixinParameterMapIdentityResults {

    @Unique
    private static final ThreadLocal<Object[]> COO$CURRENT = ThreadLocal.withInitial(() -> new Object[2]);

    @Redirect(method = "lambda$matches$6", require = 0, at = @At(value = "INVOKE",
            target = "Ljava/util/HashMap;computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;"))
    @SuppressWarnings("unchecked")
    private static Object coo$byInstance(HashMap<Object, Object> shared, Object key, Function<Object, Object> compute) {
        if (!CoOConfig.lithostitchedIdentityDensityValues || !(key instanceof DensityFunction)) {
            return shared.computeIfAbsent(key, compute);
        }
        Object[] current = COO$CURRENT.get();
        IdentityHashMap<Object, Object> values;
        if (current[0] != shared) {
            // a new biome lookup: its map is new, so start over (and drop the old lookup's map)
            values = new IdentityHashMap<>();
            current[0] = shared;
            current[1] = values;
        } else {
            values = (IdentityHashMap<Object, Object>) current[1];
        }
        Object value = values.get(key);
        if (value == null) {
            value = compute.apply(key);
            values.put(key, value);
        }
        return value;
    }
}
