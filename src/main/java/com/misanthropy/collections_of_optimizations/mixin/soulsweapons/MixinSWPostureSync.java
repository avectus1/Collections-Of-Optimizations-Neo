package com.misanthropy.collections_of_optimizations.mixin.soulsweapons;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SoulsSyncMemo;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.soulsweaponry.entitydata.PostureData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Send the player's own posture and max posture only when they change. */
@Mixin(value = PostureData.class, remap = false)
public abstract class MixinSWPostureSync {
    @Unique
    private static final SoulsSyncMemo COO$POSTURE = new SoulsSyncMemo();
    @Unique
    private static final SoulsSyncMemo COO$MAX = new SoulsSyncMemo();

    @Inject(method = "syncData", at = @At("HEAD"), cancellable = true)
    private static void coo$postureChanges(int posture, ServerPlayer player, CallbackInfo ci) {
        if (CoOConfig.soulsweaponsSendBarsOnChange && COO$POSTURE.unchanged(player, List.of(posture))) {
            ci.cancel();
        }
    }

    @Inject(method = "syncMaxPosture", at = @At("HEAD"), cancellable = true)
    private static void coo$maxChanges(int maxPosture, ServerPlayer player, CallbackInfo ci) {
        if (CoOConfig.soulsweaponsSendBarsOnChange && COO$MAX.unchanged(player, List.of(maxPosture))) {
            ci.cancel();
        }
    }
}
