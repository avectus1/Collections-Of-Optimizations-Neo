package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.LightPollBudget;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Deque;

/**
 * Vanilla turns on the light of a tenth of the waiting chunks every frame, and all of them in one frame once a
 * thousand are waiting, which at a high render distance is the biggest stall while chunks stream in. Keep vanilla's
 * share per frame but stop when the frame's time budget runs out; after a few short frames in a row the full share
 * runs again so the queue always drains. Same light, spread over more frames.
 */
@Mixin(value = ClientLevel.class, remap = false)
public abstract class MixinClientLevelLightPollBudget {

    @Shadow
    @Final
    private Deque<Runnable> lightUpdateQueue;

    @Inject(method = "pollLightUpdates", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$budgetedLightPoll(CallbackInfo ci) {
        if (!CoOConfig.vanillaBudgetLightPolls) {
            return;
        }
        ci.cancel();
        Deque<Runnable> queue = this.lightUpdateQueue;
        int size = queue.size();
        if (size == 0) {
            return;
        }
        int limit = size < 1000 ? Math.max(10, size / 10) : size;
        boolean catchUp = LightPollBudget.catchUp();
        long deadline = System.nanoTime() + LightPollBudget.budgetNanos(size);
        for (int index = 0; index < limit; index++) {
            Runnable update = queue.poll();
            if (update == null) {
                break;
            }
            update.run();
            if (!catchUp && index + 1 < limit && System.nanoTime() - deadline >= 0L) {
                LightPollBudget.finished(true);
                return;
            }
        }
        LightPollBudget.finished(false);
    }
}
