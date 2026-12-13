package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.LayerModelReplay;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.VillagerHeadModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.VillagerProfessionLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Villager and zombie villager outfits are up to three passes of the whole model with the same pose. Record the first
 * and copy it into the others (see {@link LayerModelReplay}). The hat is shown or hidden between passes, depending on
 * the profession, so a change of hat throws the recording away instead of copying a pass with the wrong hat (that
 * made some villagers flicker). Ported from Collections of Optimizations 6.0.19.
 */
@Mixin(value = VillagerProfessionLayer.class, remap = false)
public abstract class MixinVillagerLayerModelReplay {
    private static final String RENDER = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V";

    @Unique
    private static boolean coo$hatVisible = true;

    @WrapMethod(method = RENDER, require = 0)
    private void coo$replay(PoseStack poseStack, MultiBufferSource buffer, int light, LivingEntity entity, float limbSwing,
                            float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch,
                            Operation<Void> original) {
        if (!CoOConfig.vanillaReplayVillagerLayers || LayerModelReplay.isActive()) {
            original.call(poseStack, buffer, light, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            return;
        }
        coo$hatVisible = true;
        LayerModelReplay.begin();
        try {
            original.call(poseStack, buffer, light, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
        } finally {
            LayerModelReplay.end();
        }
    }

    @WrapOperation(method = RENDER, require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/VillagerHeadModel;hatVisible(Z)V"))
    private void coo$forgetOnHatChange(VillagerHeadModel model, boolean visible, Operation<Void> original) {
        original.call(model, visible);
        if (visible != coo$hatVisible) {
            coo$hatVisible = visible;
            LayerModelReplay.invalidate();
        }
    }
}
