package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.misanthropy.collections_of_optimizations.core.IdleEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Skips the tick of a sleeping entity (see {@link IdleEntities}); tickCount and the NeoForge tick events still run. */
@Mixin(value = ServerLevel.class, remap = false)
public abstract class MixinServerLevelIdleTick {

    @WrapWithCondition(method = "tickNonPassenger", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;tick()V"))
    private boolean coo$tickUnlessIdle(Entity entity) {
        return !((IdleEntities.State) entity).coo$skipTick();
    }
}
