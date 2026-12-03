package com.misanthropy.collections_of_optimizations.mixin.fdbosses;

import com.google.common.collect.ImmutableList;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.FdBossesPresence;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * For every player and thrown ender pearl, every time it moves, Qliphoth Awakening asks the world for every Chesed
 * kinetic field around it to add their walls to its collision. With no kinetic field loaded there is nothing to add.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(targets = "com.finderfeed.fdbosses.client.BossCommonMixinHandle", remap = false)
public abstract class MixinFdBossesKineticFieldCollision {

    @Inject(method = "entityCollidersMixin", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipKineticFieldQuery(Entity entity, Level level, List<VoxelShape> shapes, AABB box,
                                                  CallbackInfoReturnable<List<VoxelShape>> cir,
                                                  ImmutableList.Builder<VoxelShape> builder, CallbackInfo ci) {
        if (CoOConfig.fdbossesSkipKineticFieldCollision && level != null && FdBossesPresence.noKineticFields(level.isClientSide)) {
            ci.cancel();
        }
    }
}
