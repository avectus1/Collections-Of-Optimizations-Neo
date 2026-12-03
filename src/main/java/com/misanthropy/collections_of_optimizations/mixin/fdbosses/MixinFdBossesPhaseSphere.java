package com.misanthropy.collections_of_optimizations.mixin.fdbosses;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.FdBossesClientPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The Phase Sphere tick runs from the vanilla player tick, so on the client it runs for every player you can see, but
 * its client half works on one global flag and counter that belong to your own player. Run that half only for you.
 * The server half is untouched. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(targets = "com.finderfeed.fdbosses.content.items.chesed.PhaseSphereHandler", remap = false)
public abstract class MixinFdBossesPhaseSphere {

    @Inject(method = "onChesedItemUse", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$phaseSphereLocalPlayerOnly(Player player, CallbackInfo ci) {
        if (!CoOConfig.fdbossesLocalOnlyPhaseSphereTick || player instanceof ServerPlayer || !player.level().isClientSide) {
            return;
        }
        if (!FdBossesClientPlayer.isLocalPlayer(player)) {
            ci.cancel();
        }
    }
}
