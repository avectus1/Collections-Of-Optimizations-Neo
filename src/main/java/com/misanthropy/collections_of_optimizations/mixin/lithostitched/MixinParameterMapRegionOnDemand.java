package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.misanthropy.collections_of_optimizations.core.InjectorRegionFrames;
import dev.worldgen.lithostitched.impl.worldgen.biomeinjector.region.RegionManager;
import java.util.Optional;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Works out a deferred Lithostitched region (see {@link InjectorRegionFrames}) when a region filter needs it. */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.impl.worldgen.biomeinjector.internal.ParameterMap", remap = false)
public abstract class MixinParameterMapRegionOnDemand {

    @Shadow @Final private Optional<?> region;

    @ModifyVariable(method = "matches", at = @At("HEAD"), argsOnly = true, require = 0)
    private ResourceKey<?> coo$resolveRegion(ResourceKey<?> currentRegion) {
        if (currentRegion != InjectorRegionFrames.PENDING || this.region.isEmpty()) {
            return currentRegion;
        }
        RegionManager manager = (RegionManager) InjectorRegionFrames.manager();
        return InjectorRegionFrames.resolve((context, biome) -> manager.getRegion(context, (net.minecraft.core.Holder) biome));
    }
}
