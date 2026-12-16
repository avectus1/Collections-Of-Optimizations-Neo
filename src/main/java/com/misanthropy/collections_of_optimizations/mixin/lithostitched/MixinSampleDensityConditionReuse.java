package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.level.levelgen.DensityFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Lithostitched's sample_density placement condition rebuilds its whole density function (new noise instances
 * included) for every position it tests, then samples it once. The rebuilt function depends only on the world's
 * seed, random state and noise settings, so keep the last one and sample that.
 */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.worldgen.placementcondition.SampleDensityPlacementCondition", remap = false)
public abstract class MixinSampleDensityConditionReuse {

    @Unique
    private volatile Object[] coo$built;

    @WrapOperation(method = "test", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/levelgen/DensityFunction;mapAll(Lnet/minecraft/world/level/levelgen/DensityFunction$Visitor;)Lnet/minecraft/world/level/levelgen/DensityFunction;"))
    private DensityFunction coo$reuseBuilt(DensityFunction function, DensityFunction.Visitor wrapper, Operation<DensityFunction> original) {
        if (!CoOConfig.lithostitchedReuseSampledDensity) {
            return original.call(function, wrapper);
        }
        Object randomState = coo$field(wrapper, "randomState");
        Object seed = coo$field(wrapper, "seed");
        Object legacy = coo$field(wrapper, "useLegacySource");
        if (randomState == null || seed == null || legacy == null) {
            return original.call(function, wrapper);
        }
        Object[] built = coo$built;
        if (built != null && built[0] == function && built[1] == randomState && built[2].equals(seed) && built[3].equals(legacy)) {
            return (DensityFunction) built[4];
        }
        DensityFunction result = original.call(function, wrapper);
        coo$built = new Object[]{function, randomState, seed, legacy, result};
        return result;
    }

    @Unique
    private static final java.util.Map<String, java.lang.reflect.Field> COO$FIELDS = new java.util.concurrent.ConcurrentHashMap<>();

    @Unique
    private static Object coo$field(Object wrapper, String name) {
        try {
            java.lang.reflect.Field field = COO$FIELDS.get(name);
            if (field == null) {
                field = wrapper.getClass().getDeclaredField(name);
                field.setAccessible(true);
                COO$FIELDS.put(name, field);
            }
            return field.get(wrapper);
        } catch (ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }
}
