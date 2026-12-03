package com.misanthropy.collections_of_optimizations.mixin.fdbosses;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.FdBossesPresence;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Qliphoth Awakening asks the world for every boss spawner in a 200 block cube on every block break, placement and
 * explosion to protect boss arenas. With no spawner loaded there is no arena to protect.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(targets = "com.finderfeed.fdbosses.BossEvents", remap = false)
public abstract class MixinFdBossesArenaProtection {

    @Inject(method = "preventArenaDestruction(Lnet/neoforged/neoforge/event/level/BlockEvent$BreakEvent;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipArenaBreakScan(BlockEvent.BreakEvent event, CallbackInfo ci) {
        if (CoOConfig.fdbossesSkipArenaProtectionScan && FdBossesPresence.noServerSpawners()) {
            ci.cancel();
        }
    }

    @Inject(method = "preventArenaDestruction(Lnet/neoforged/neoforge/event/level/BlockEvent$EntityPlaceEvent;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipArenaPlaceScan(BlockEvent.EntityPlaceEvent event, CallbackInfo ci) {
        if (CoOConfig.fdbossesSkipArenaProtectionScan && FdBossesPresence.noServerSpawners()) {
            ci.cancel();
        }
    }

    @Inject(method = "preventArenaDestruction(Lnet/neoforged/neoforge/event/level/ExplosionEvent$Detonate;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$skipArenaExplosionScan(ExplosionEvent.Detonate event, CallbackInfo ci) {
        if (CoOConfig.fdbossesSkipArenaProtectionScan && FdBossesPresence.noServerSpawners()) {
            ci.cancel();
        }
    }
}
