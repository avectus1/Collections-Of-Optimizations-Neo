package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.misanthropy.collections_of_optimizations.core.LanternLod;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Don't draw lanterns the chunk mesh already shows as plain blocks. */
@Pseudo
@Mixin(targets = "dev.rilith.swinginglanterns.client.render.SwingingLanternRenderer", remap = false)
public abstract class MixinSwingingLanternRendererLod {

    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$skipMeshedLantern(BlockEntity be, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci) {
        if (LanternLod.skipRender(be.getBlockPos())) ci.cancel();
    }
}
