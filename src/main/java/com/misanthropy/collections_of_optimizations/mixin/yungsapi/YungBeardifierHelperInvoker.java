package com.misanthropy.collections_of_optimizations.mixin.yungsapi;

import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.aquiferoverride.AquiferOverride;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = EnhancedBeardifierHelper.class, remap = false)
public interface YungBeardifierHelperInvoker {
    @Invoker("updateAquiferOverrideMask")
    static void coo$updateAquiferOverrideMask(EnhancedBeardifierData data, AquiferOverride override, int x, int y, int z) {
        throw new AssertionError();
    }
}
