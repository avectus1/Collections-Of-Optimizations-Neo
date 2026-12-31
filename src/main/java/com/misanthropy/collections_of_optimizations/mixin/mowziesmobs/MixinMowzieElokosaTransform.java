package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.client.model.tools.geckolib.MowzieGeoModel;
import com.bobmowzie.mowziesmobs.client.render.entity.layer.ElokosaTransformGeoLayer;
import com.bobmowzie.mowziesmobs.server.entity.elokosa.EntityElokosa;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import software.bernie.geckolib.cache.object.BakedGeoModel;

/**
 * The Elokosa's day/night transformation layer draws the whole model again every frame, fully transparent except
 * while it transforms. Skip the draw when its opacity is exactly zero.
 */
@Mixin(value = ElokosaTransformGeoLayer.class, remap = false)
public abstract class MixinMowzieElokosaTransform {
    @Shadow
    private float getOpacity(EntityElokosa entity, MowzieGeoModel<EntityElokosa> model) {
        throw new AssertionError();
    }

    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/bobmowzie/mowziesmobs/server/entity/elokosa/EntityElokosa;Lsoftware/bernie/geckolib/cache/object/BakedGeoModel;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/VertexConsumer;FII)V", at = @At("HEAD"), cancellable = true)
    @SuppressWarnings("unchecked")
    private void coo$skipInvisible(PoseStack pose, EntityElokosa entity, BakedGeoModel model, RenderType type, MultiBufferSource buffers, VertexConsumer buffer, float partialTick, int light, int overlay, CallbackInfo ci) {
        if (CoOConfig.mowziesmobsSkipBlankElokosaTransform
                && ((ElokosaTransformGeoLayer) (Object) this).getRenderer().getGeoModel() instanceof MowzieGeoModel<?> geo
                && this.getOpacity(entity, (MowzieGeoModel<EntityElokosa>) geo) == 0.0F) {
            ci.cancel();
        }
    }
}
