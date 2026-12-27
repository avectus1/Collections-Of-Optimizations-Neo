package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.datafixers.util.Either;
import dev.worldgen.lithostitched.api.worldgen.biomeinjector.BiomeInjector;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.util.InclusiveRange;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.levelgen.DensityFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Checks a parameter map's climate conditions before anything else. A map matches only if every condition
 * holds, so when a climate condition fails the answer is false whatever order the conditions are read in;
 * Lithostitched reads them in hash map order and may evaluate density functions (the expensive part) before
 * it reaches the failing climate check. The answer never changes, only how much is computed to reach it.
 */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.impl.worldgen.biomeinjector.internal.ParameterMap", remap = false)
public abstract class MixinParameterMapClimateFirst {
    @Shadow private Map<Either<BiomeInjector.ClimateParameter, DensityFunction>, InclusiveRange<Double>> parameters;

    @Unique private volatile BiomeInjector.ClimateParameter[] coo$climate;
    @Unique private volatile InclusiveRange<Double>[] coo$climateRanges;

    @Inject(method = "mapAll", at = @At("TAIL"), require = 0)
    private void coo$forgetClimate(CallbackInfo ci) {
        this.coo$climate = null;
    }

    @SuppressWarnings("unchecked")
    @Unique
    private BiomeInjector.ClimateParameter[] coo$climate() {
        BiomeInjector.ClimateParameter[] climate = this.coo$climate;
        if (climate == null) {
            List<BiomeInjector.ClimateParameter> keys = new ArrayList<>();
            List<InclusiveRange<Double>> ranges = new ArrayList<>();
            for (Map.Entry<Either<BiomeInjector.ClimateParameter, DensityFunction>, InclusiveRange<Double>> entry : this.parameters.entrySet()) {
                Optional<BiomeInjector.ClimateParameter> left = entry.getKey().left();
                if (left.isPresent()) {
                    keys.add(left.get());
                    ranges.add(entry.getValue());
                }
            }
            this.coo$climateRanges = ranges.toArray(new InclusiveRange[0]);
            climate = keys.toArray(new BiomeInjector.ClimateParameter[0]);
            this.coo$climate = climate;
        }
        return climate;
    }

    /** Folded into the region check that opens matches(): a failing climate condition answers false right there. */
    @Redirect(method = "matches", require = 0, at = @At(value = "INVOKE", target = "Ljava/util/Optional;orElse(Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object coo$climateFirst(Optional<Object> regionMatches, Object fallback, DensityFunction.FunctionContext context, Climate.TargetPoint point) {
        if (CoOConfig.lithostitchedClimateFirst) {
            BiomeInjector.ClimateParameter[] climate = this.coo$climate();
            if (climate.length != 0) {
                InclusiveRange<Double>[] ranges = this.coo$climateRanges;
                for (int i = 0; i < climate.length && i < ranges.length; i++) {
                    // the same value, computed the same way, as Lithostitched's own climate check
                    double value = (double) climate[i].getter.apply(point).longValue() / 10000.0;
                    if (!ranges[i].isValueInRange(value)) return Boolean.FALSE;
                }
            }
        }
        return regionMatches.orElse(fallback);
    }
}
