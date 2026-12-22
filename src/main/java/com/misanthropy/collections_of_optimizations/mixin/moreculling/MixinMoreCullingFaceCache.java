package com.misanthropy.collections_of_optimizations.mixin.moreculling;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.MoreCullingFaceCache;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Per-thread answers for More Culling's face test, see {@link MoreCullingFaceCache}. Same culling. */
@Pseudo
@Mixin(targets = "ca.fxco.moreculling.utils.CullingUtils", remap = false)
public abstract class MixinMoreCullingFaceCache {

    @Inject(method = "shouldDrawFace", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$cachedFace(BlockGetter world, BlockState thisState, BlockState sideState, BlockPos thisPos, BlockPos sidePos,
                                       Direction side, CallbackInfoReturnable<Boolean> cir) {
        if (!CoOConfig.morecullingCacheFaces || side == null) {
            return;
        }
        MoreCullingFaceCache cache = MoreCullingFaceCache.get();
        if (cache.computing) {
            return;
        }
        int known = cache.lookup(thisState, sideState, side);
        if (known >= 0) {
            cir.setReturnValue(known != 0);
            return;
        }
        boolean value;
        cache.computing = true;
        try {
            value = MoreCullingUtilsInvoker.coo$shouldDrawFace(world, thisState, sideState, thisPos, sidePos, side);
        } finally {
            cache.computing = false;
        }
        cache.store(thisState, sideState, side, value);
        cir.setReturnValue(value);
    }
}
