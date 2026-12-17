package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.sugar.Local;
import com.misanthropy.collections_of_optimizations.core.InjectorRegionFrames;
import com.misanthropy.collections_of_optimizations.core.LithostitchedReplaceIndex;
import dev.worldgen.lithostitched.impl.worldgen.biomeinjector.ReplacePartially;
import net.minecraft.world.level.biome.Climate;
import dev.worldgen.lithostitched.impl.worldgen.biomeinjector.region.RegionManager;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.DensityFunction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lithostitched works out the region of every biome cell it resolves (a density function sample), but the region is
 * only ever compared against the region filter of an injector, and Lithostitched's own data puts every biome in a
 * default region. When none of the loaded injectors has a region filter, the answer is never looked at, so skip the
 * sample. Any injector with a filter (or one CoO can't inspect) keeps the stock lookup for the whole biome source.
 */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.impl.worldgen.biomeinjector.internal.InjectorBiomeSource", remap = false)
public abstract class MixinInjectorRegionOnDemand {

    @Unique
    private static final ResourceKey<?> COO$UNUSED_REGION =
            ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath("collections_of_optimizations", "unused_region"));

    @Shadow @Final private Map<?, List<?>> injectorsByType;

    @Unique private volatile boolean coo$regionsUnused;

    @Inject(method = "applyInjectors", at = @At("TAIL"), require = 0)
    private void coo$checkRegionFilters(CallbackInfo ci) {
        boolean unused = true;
        try {
            outer:
            for (List<?> injectors : injectorsByType.values()) {
                for (Object injector : injectors) {
                    Method parameters;
                    try {
                        parameters = injector.getClass().getMethod("parameters");
                    } catch (NoSuchMethodException e) {
                        String name = injector.getClass().getSimpleName();
                        // ReplaceFully and AddPoints never see the region
                        if (name.equals("ReplaceFully") || name.equals("AddPoints")) {
                            continue;
                        }
                        unused = false;
                        break outer;
                    }
                    Object map = parameters.invoke(injector);
                    Field region = map.getClass().getDeclaredField("region");
                    region.setAccessible(true);
                    if (!(region.get(map) instanceof Optional<?> optional) || optional.isPresent()) {
                        unused = false;
                        break outer;
                    }
                }
            }
        } catch (Throwable t) {
            unused = false;
        }
        this.coo$regionsUnused = unused;
    }

    @WrapOperation(method = "getNoiseBiome", require = 0, at = @At(value = "INVOKE",
            target = "Ldev/worldgen/lithostitched/impl/worldgen/biomeinjector/region/RegionManager;getRegion(Lnet/minecraft/world/level/levelgen/DensityFunction$FunctionContext;Lnet/minecraft/core/Holder;)Lnet/minecraft/resources/ResourceKey;"))
    private ResourceKey<?> coo$regionOnDemand(RegionManager manager, DensityFunction.FunctionContext context, Holder<?> biome, Operation<ResourceKey<?>> original) {
        if (CoOConfig.lithostitchedSkipUnusedRegions && this.coo$regionsUnused) {
            return COO$UNUSED_REGION;
        }
        if (CoOConfig.lithostitchedLazyRegions) {
            InjectorRegionFrames.Frame frame = InjectorRegionFrames.top();
            if (frame != null) {
                frame.defer(manager, context, biome);
                return InjectorRegionFrames.PENDING;
            }
        }
        return original.call(manager, context, biome);
    }

    /** One frame per (possibly nested) biome lookup, so a deferred region always belongs to its own lookup. */
    @WrapMethod(method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;")
    private Holder<?> coo$regionFrame(int x, int y, int z, Climate.Sampler sampler, Operation<Holder<?>> original) {
        if (!CoOConfig.lithostitchedLazyRegions) {
            return original.call(x, y, z, sampler);
        }
        InjectorRegionFrames.push();
        try {
            return original.call(x, y, z, sampler);
        } finally {
            InjectorRegionFrames.pop();
        }
    }

    /** Only the injectors that target the biome at hand, in the same order: the others return false at once anyway. */
    @WrapOperation(method = "getNoiseBiome", require = 0, at = @At(value = "INVOKE",
            target = "Ljava/util/Map;getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object coo$replacementsForBiome(Map<?, ?> map, Object key, Object fallback, Operation<Object> original,
                                            @Local(ordinal = 0) Holder<?> biome) {
        Object result = original.call(map, key, fallback);
        if (!CoOConfig.lithostitchedReplaceByBiome || key != ReplacePartially.CODEC || !(result instanceof List<?> list) || list.size() < 2) {
            return result;
        }
        LithostitchedReplaceIndex index = coo$replaceIndex;
        if (index == null || index.source != list) {
            index = new LithostitchedReplaceIndex(list);
            coo$replaceIndex = index;
        }
        return index.forBiome(biome);
    }

    @Unique private volatile LithostitchedReplaceIndex coo$replaceIndex;

}
