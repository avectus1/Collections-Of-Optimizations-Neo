package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CitadelPathQueue;
import com.github.alexthe666.citadel.server.entity.pathfinding.raycoms.Pathfinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Citadel's pathfinding queue has no limit, so with many Alex's mobs asking for paths at once the answers that
 * finally arrive are minutes old. Cap it at {@link CitadelPathQueue#CAPACITY} waiting jobs; see the PathResult half.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = Pathfinding.class, remap = false)
public abstract class MixinCitadelPathBoundedQueue {

    @WrapOperation(method = "getExecutor", require = 0, at = @At(value = "NEW", target = "java/util/concurrent/ThreadPoolExecutor"))
    private static ThreadPoolExecutor coo$boundedQueue(int core, int max, long keepAlive, TimeUnit unit, BlockingQueue<Runnable> queue,
                                                       ThreadFactory factory, Operation<ThreadPoolExecutor> original) {
        if (!CoOConfig.citadelBoundedPathQueue) {
            return original.call(core, max, keepAlive, unit, queue, factory);
        }
        ThreadPoolExecutor executor = original.call(core, max, keepAlive, unit, new ArrayBlockingQueue<Runnable>(CitadelPathQueue.CAPACITY), factory);
        // only reached in the rare race past the full check in PathResult#startJob
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return executor;
    }
}
