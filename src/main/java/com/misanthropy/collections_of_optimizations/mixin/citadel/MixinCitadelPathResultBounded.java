package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CitadelPathQueue;
import com.github.alexthe666.citadel.server.entity.pathfinding.raycoms.PathFindingStatus;
import com.github.alexthe666.citadel.server.entity.pathfinding.raycoms.PathResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.ExecutorService;

/**
 * When Citadel's path queue is full, refuse the new job right away (the mob asks again later) instead of queueing
 * it behind hundreds of others. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = PathResult.class, remap = false)
public abstract class MixinCitadelPathResultBounded {

    @Inject(method = "startJob", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$refuseWhenBacklogged(ExecutorService executor, CallbackInfo ci) {
        if (CoOConfig.citadelBoundedPathQueue && CitadelPathQueue.full(executor)) {
            PathResult<?> self = (PathResult<?>) (Object) this;
            self.setStatus(PathFindingStatus.CANCELLED);
            self.cancel();
            ci.cancel();
        }
    }
}
