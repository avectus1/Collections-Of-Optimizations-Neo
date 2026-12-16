package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Entity mesh reuse (see {@link MeshReuse}). Wraps only the renderer itself: shadows, fire and hitboxes always draw. */
@Mixin(EntityRenderDispatcher.class)
public abstract class MixinEntityRenderDispatcherMeshReuse {

    @WrapOperation(method = "render", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private <E extends Entity> void coo$reuseEntityMesh(EntityRenderer<? super E> renderer, E entity, float yaw, float partialTick,
                                                       PoseStack poseStack, MultiBufferSource buffers, int light, Operation<Void> original) {
        MeshReuse.renderEntity(renderer, entity, poseStack, buffers, light,
                target -> original.call(renderer, entity, yaw, partialTick, poseStack, target, light));
    }

    @Inject(method = "onResourceManagerReload", at = @At("TAIL"), require = 0)
    private void coo$resetMeshReuse(net.minecraft.server.packs.resources.ResourceManager manager, CallbackInfo ci) {
        MeshReuse.reset();
    }
}
