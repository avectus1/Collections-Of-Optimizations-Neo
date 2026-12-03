package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.LayerModelReplay;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.VillagerProfessionLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Villager and zombie villager outfits are up to three passes of the whole model with the same pose. Record the first
 * and copy it into the others (see {@link LayerModelReplay}). Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = VillagerProfessionLayer.class, remap = false)
public abstract class MixinVillagerLayerModelReplay {

    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("HEAD"), require = 0)
    private void coo$beginReplay(PoseStack poseStack, MultiBufferSource buffer, int packedLight, LivingEntity entity,
                                 float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                                 float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (CoOConfig.vanillaReplayVillagerLayers) {
            LayerModelReplay.begin();
        }
    }

    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("RETURN"), require = 0)
    private void coo$endReplay(PoseStack poseStack, MultiBufferSource buffer, int packedLight, LivingEntity entity,
                               float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                               float netHeadYaw, float headPitch, CallbackInfo ci) {
        LayerModelReplay.end();
    }
}
