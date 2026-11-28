package com.misanthropy.collections_of_optimizations.mixin.guardvillagers;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tallestegg.guardvillagers.common.entities.Guard;

/**
 * Guards spawned with a village are created during world generation, which runs on worker threads (many of them
 * with C2ME). Guard#finalizeSpawn read the biome for its outfit from the guard's ServerLevel instead of the
 * generation region it was handed, so a worker thread asked the server for a chunk that was still being
 * generated: with C2ME that stalls or deadlocks chunk generation around new villages. Read the biome from the
 * region that is spawning the guard instead; outside world generation both are the same level.
 */
@Mixin(value = Guard.class, remap = false)
public abstract class MixinGuardWorldgenVariant {
    @WrapOperation(
            method = "finalizeSpawn",
            at = @At(value = "INVOKE", target = "Ltallestegg/guardvillagers/common/entities/Guard;getVariantFromBiome(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;)Ljava/lang/String;"),
            require = 0
    )
    private String coo$variantFromSpawningLevel(LevelAccessor level, BlockPos pos, Operation<String> original, ServerLevelAccessor spawningLevel) {
        if (CoOConfig.guardVillagersWorldgenVariant && level instanceof Level && spawningLevel != level) {
            return original.call(spawningLevel, pos);
        }
        return original.call(level, pos);
    }
}
