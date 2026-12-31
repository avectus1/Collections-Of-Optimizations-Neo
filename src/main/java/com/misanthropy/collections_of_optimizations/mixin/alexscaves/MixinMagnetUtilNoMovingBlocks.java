package com.misanthropy.collections_of_optimizations.mixin.alexscaves;

import com.github.alexmodguy.alexscaves.server.entity.util.MagnetUtil;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.github.alexmodguy.alexscaves.server.entity.item.AbstractMovingBlockEntity;
import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Alex's Caves looks for moving blocks around every entity every time it moves, on both sides. With none in the
 * level the search can only come back empty, so answer that directly.
 */
@Mixin(value = MagnetUtil.class, remap = false)
public abstract class MixinMagnetUtilNoMovingBlocks {
    @Inject(method = "getMovingBlockCollisions", at = @At("HEAD"), cancellable = true)
    private static void coo$noneInLevel(Entity entity, AABB box, CallbackInfoReturnable<List<VoxelShape>> cir) {
        if (CoOConfig.alexscavesSkipMovingBlockSearch && entity != null && entity.level() instanceof ClassPresence.Holder holder
                && holder.coo$classPresence().none(AbstractMovingBlockEntity.class)) {
            cir.setReturnValue(List.of());
        }
    }
}
