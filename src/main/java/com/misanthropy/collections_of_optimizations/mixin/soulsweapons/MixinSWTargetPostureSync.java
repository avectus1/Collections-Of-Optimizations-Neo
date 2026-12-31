package com.misanthropy.collections_of_optimizations.mixin.soulsweapons;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SoulsSyncMemo;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.soulsweaponry.entitydata.TargetPostureData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The target posture bar was sent to every player every tick, changed or not (and reset every tick with no target). */
@Mixin(value = TargetPostureData.class, remap = false)
public abstract class MixinSWTargetPostureSync {
    @Unique
    private static final SoulsSyncMemo COO$SENT = new SoulsSyncMemo();

    @Inject(method = "syncData", at = @At("HEAD"), cancellable = true)
    private static void coo$onlyChanges(int posture, String name, int maxPosture, ServerPlayer player, CallbackInfo ci) {
        if (CoOConfig.soulsweaponsSendBarsOnChange && COO$SENT.unchanged(player, List.of(posture, String.valueOf(name), maxPosture))) {
            ci.cancel();
        }
    }
}
