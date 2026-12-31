package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import java.util.function.BooleanSupplier;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Test mode only (COO_VERIFY_PRESENCE): every ten seconds, check the per-class counts against the level's entity list. */
@Mixin(ServerLevel.class)
public abstract class MixinServerLevelPresenceVerify {
    @Inject(method = "tick", at = @At("TAIL"))
    private void coo$verifyCounts(BooleanSupplier hasTime, CallbackInfo ci) {
        if (ClassPresence.VERIFY) {
            ServerLevel level = (ServerLevel) (Object) this;
            if (level.getGameTime() % 200 == 0) {
                ((ClassPresence.Holder) level).coo$classPresence().verifyAgainst(level.getAllEntities(), level.dimension().location().toString());
            }
        }
    }
}
