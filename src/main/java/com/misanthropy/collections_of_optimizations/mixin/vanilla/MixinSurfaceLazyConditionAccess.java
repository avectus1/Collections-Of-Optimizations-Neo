package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.SurfaceLazyAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$LazyCondition")
public abstract class MixinSurfaceLazyConditionAccess implements SurfaceLazyAccess {
    @Shadow @Final protected net.minecraft.world.level.levelgen.SurfaceRules.Context context;

    @Override
    public Object coo$context() {
        return this.context;
    }
}
