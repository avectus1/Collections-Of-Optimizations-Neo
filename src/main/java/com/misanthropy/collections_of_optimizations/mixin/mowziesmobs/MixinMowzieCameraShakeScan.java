package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.client.ClientEventHandler;
import com.bobmowzie.mowziesmobs.server.entity.effects.EntityCameraShake;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ClassPresence;
import java.util.List;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Every frame, Mowzie searches 20 blocks around the player for camera shake entities. With none in the client level
 * (almost always), answer the empty list without searching.
 */
@Mixin(value = ClientEventHandler.class, remap = false)
public abstract class MixinMowzieCameraShakeScan {
    @WrapOperation(method = "onSetupCamera", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getEntitiesOfClass(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;", remap = true), require = 0)
    private static <T extends net.minecraft.world.entity.Entity> List<T> coo$noShakes(Level level, Class<T> type, AABB box, Operation<List<T>> original) {
        if (CoOConfig.mowziesmobsCacheCameraShakeScan && type == EntityCameraShake.class
                && level instanceof ClassPresence.Holder holder && holder.coo$classPresence().none(type)) {
            return List.of();
        }
        return original.call(level, type, box);
    }
}
