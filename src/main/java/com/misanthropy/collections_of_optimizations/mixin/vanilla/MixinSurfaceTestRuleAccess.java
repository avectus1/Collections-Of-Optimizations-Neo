package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.SurfaceLazyAccess;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$TestRule")
public abstract class MixinSurfaceTestRuleAccess implements SurfaceLazyAccess.Test {
    @Shadow @Final private SurfaceRules.Condition condition;
    @Shadow @Final private SurfaceRules.SurfaceRule followup;

    @Override
    public Object coo$condition() {
        return this.condition;
    }

    @Override
    public Object coo$followup() {
        return this.followup;
    }
}
