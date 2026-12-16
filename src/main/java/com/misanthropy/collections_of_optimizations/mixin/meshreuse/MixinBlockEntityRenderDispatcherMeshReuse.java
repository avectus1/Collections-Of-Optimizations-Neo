package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Block entity mesh reuse in the level pass (see {@link MeshReuse}); item rendering of block entities is untouched. */
@Mixin(BlockEntityRenderDispatcher.class)
public abstract class MixinBlockEntityRenderDispatcherMeshReuse {

    @WrapOperation(method = "setupAndRender", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderer;render(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V"))
    private static <T extends BlockEntity> void coo$reuseBlockEntityMesh(BlockEntityRenderer<T> renderer, T blockEntity, float partialTick,
                                                                         PoseStack poseStack, MultiBufferSource buffers, int light, int overlay,
                                                                         Operation<Void> original) {
        MeshReuse.renderBlockEntity(renderer, blockEntity, poseStack, buffers, light, overlay,
                target -> original.call(renderer, blockEntity, partialTick, poseStack, target, light, overlay));
    }
}
