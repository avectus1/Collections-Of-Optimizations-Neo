package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.client.particle.FireworkParticles;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * The firework starter uses the spark it asked the particle engine for without checking it. When a particle mod
 * (culling, limits) declines the spark the engine hands back null and the game crashes. Skip that spark instead.
 * Only a NullPointerException right after a declined spark is swallowed; anything else still crashes as before.
 */
@Mixin(value = FireworkParticles.Starter.class, remap = false)
public abstract class MixinFireworkNullSpark {
    @Unique
    private boolean coo$sparkDeclined;

    @WrapOperation(method = "createParticle",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;createParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)Lnet/minecraft/client/particle/Particle;"),
            require = 0)
    private Particle coo$noteDeclinedSpark(ParticleEngine engine, ParticleOptions options, double x, double y, double z,
                                          double xd, double yd, double zd, Operation<Particle> original) {
        Particle spark = original.call(engine, options, x, y, z, xd, yd, zd);
        this.coo$sparkDeclined = spark == null;
        return spark;
    }

    @WrapMethod(method = "createParticle", require = 0)
    private void coo$skipDeclinedSpark(double x, double y, double z, double xd, double yd, double zd,
                                       IntList colors, IntList fadeColors, boolean trail, boolean twinkle, Operation<Void> original) {
        this.coo$sparkDeclined = false;
        try {
            original.call(x, y, z, xd, yd, zd, colors, fadeColors, trail, twinkle);
        } catch (NullPointerException e) {
            if (!CoOConfig.vanillaSkipDeclinedFireworkSpark || !this.coo$sparkDeclined) {
                throw e;
            }
        }
    }
}
