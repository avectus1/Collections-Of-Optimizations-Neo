package com.misanthropy.collections_of_optimizations.mixin.alexscaves;

import com.bawnorton.mixinsquared.TargetHandler;
import com.github.alexmodguy.alexscaves.server.entity.util.ShakesScreen;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Every frame Alex's Caves lists every mob within 64 blocks of the camera to find the ones that shake the screen
 * (Tremorzilla and friends). With none of them in the client level, the list is empty without searching.
 */
@Mixin(value = Camera.class, priority = 1500)
public abstract class MixinACCameraShakeScan {
    @TargetHandler(mixin = "com.github.alexmodguy.alexscaves.mixin.client.CameraMixin", name = "ac_onSyncedDataUpdated")
    @WrapOperation(method = "@MixinSquared:Handler", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getEntitiesOfClass(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"), require = 0)
    private <T extends Entity> List<T> coo$noShakers(ClientLevel level, Class<T> type, AABB box, Predicate<? super T> filter, Operation<List<T>> original) {
        if (CoOConfig.alexscavesSkipCameraShakeScan && level instanceof ClassPresence.Holder holder && holder.coo$classPresence().none(ShakesScreen.class)) {
            return List.of();
        }
        return original.call(level, type, box, filter);
    }
}
