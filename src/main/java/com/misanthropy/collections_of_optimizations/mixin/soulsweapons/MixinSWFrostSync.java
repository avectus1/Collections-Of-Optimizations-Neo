package com.misanthropy.collections_of_optimizations.mixin.soulsweapons;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SoulsSyncMemo;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.soulsweaponry.entitydata.FrostData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Send the frost bar only when it changes. */
@Mixin(value = FrostData.class, remap = false)
public abstract class MixinSWFrostSync {
    @Unique
    private static final SoulsSyncMemo COO$SENT = new SoulsSyncMemo();

    @Inject(method = "syncFrostData", at = @At("HEAD"), cancellable = true)
    private static void coo$onlyChanges(int frost, boolean coolingDown, ServerPlayer player, CallbackInfo ci) {
        if (CoOConfig.soulsweaponsSendBarsOnChange && COO$SENT.unchanged(player, List.of(frost, coolingDown))) {
            ci.cancel();
        }
    }
}
