package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.SurfaceLazyAccess;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SurfaceRules.Context.class)
public abstract class MixinSurfaceContextAccess implements SurfaceLazyAccess.Context {
    @Shadow long lastUpdateXZ;
    @Shadow long lastUpdateY;

    @Override
    public long coo$lastUpdateXZ() {
        return this.lastUpdateXZ;
    }

    @Override
    public long coo$lastUpdateY() {
        return this.lastUpdateY;
    }
}
