package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Every rotated model part makes a new quaternion only to hand it to the pose stack, which reads it and lets it go.
 * On the render thread, hand out one reused quaternion instead; rotationZYX overwrites all of it first.
 * Other threads keep the vanilla allocation.
 */
@Mixin(ModelPart.class)
public abstract class MixinModelPartRotationReuse {
    @Unique
    private static final Quaternionf COO$ROTATION = new Quaternionf();

    @WrapOperation(method = "translateAndRotate", at = @At(value = "NEW", target = "()Lorg/joml/Quaternionf;"), require = 0)
    private Quaternionf coo$reuse(Operation<Quaternionf> original) {
        if (CoOConfig.vanillaReuseModelPartRotation && RenderSystem.isOnRenderThread()) {
            return COO$ROTATION;
        }
        return original.call();
    }
}
