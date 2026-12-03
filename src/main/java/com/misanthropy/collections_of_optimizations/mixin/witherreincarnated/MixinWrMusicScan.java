package com.misanthropy.collections_of_optimizations.mixin.witherreincarnated;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.WrState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

/** The boss music check walks every client entity each tick looking for a Wither; skip it while none is loaded. */
@Mixin(targets = "com.alexander.witherreincarnated.events.HandleWitherMusicEvent", remap = false)
public abstract class MixinWrMusicScan {

    @WrapOperation(method = "tickMusic", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;"))
    private static Iterable<Entity> coo$skipScanWithoutWithers(ClientLevel level, Operation<Iterable<Entity>> original) {
        if (CoOConfig.witherreincarnatedSkipIdleWitherScans && !WrState.anyOnClient()) {
            return List.of();
        }
        return original.call(level);
    }
}
