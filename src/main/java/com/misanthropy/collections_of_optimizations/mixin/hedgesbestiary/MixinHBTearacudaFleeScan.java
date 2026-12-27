package com.misanthropy.collections_of_optimizations.mixin.hedgesbestiary;

import com.hedge.hedges_bestiary.entity.living.TearacudaEntity;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

/** Tearacudas (schools of up to eight) search their twenty block box for predators less often. */
@Mixin(value = AvoidEntityGoal.class, remap = false)
public abstract class MixinHBTearacudaFleeScan {
    @Shadow @Final protected PathfinderMob mob;

    @Unique
    private int coo$skippedScans;

    @WrapMethod(method = "canUse", require = 0)
    private boolean coo$throttleTearacudaFleeScan(Operation<Boolean> original) {
        // goals run on even ticks, so the interval counts in pairs of ticks
        int scanEvery = CoOConfig.hedgesbestiaryTearacudaFleeScanInterval / 2;
        if (scanEvery > 1 && this.mob instanceof TearacudaEntity && ++this.coo$skippedScans < scanEvery) {
            return false;
        }
        boolean fleeing = original.call();
        this.coo$skippedScans = fleeing ? scanEvery : 0;
        return fleeing;
    }
}
