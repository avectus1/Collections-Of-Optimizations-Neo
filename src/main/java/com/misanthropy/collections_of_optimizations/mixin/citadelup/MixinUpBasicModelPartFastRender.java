package com.misanthropy.collections_of_optimizations.mixin.citadelup;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CitadelModelVertices;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import com.citadel.client.model.basic.BasicModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Same as the Citadel patch of this name, for Citadel UP (com.citadel package, same citadel mod id). */
@Mixin(value = BasicModelPart.class, remap = false)
public abstract class MixinUpBasicModelPartFastRender {

    @Shadow @org.spongepowered.asm.mixin.Final
    private ObjectList<?> cubeList;

    @Unique
    private CitadelModelVertices coo$vertices;

    @Shadow
    private void doRender(PoseStack.Pose pose, VertexConsumer consumer, int light, int overlay, int color) {
        throw new AssertionError();
    }

    @Inject(method = "doRender", at = @At("HEAD"), cancellable = true)
    private void coo$renderThroughWriter(PoseStack.Pose pose, VertexConsumer consumer, int light, int overlay, int color, CallbackInfo ci) {
        if (!CoOConfig.citadelFastModelRender) {
            return;
        }
        VertexBufferWriter writer = VertexBufferWriter.tryOf(consumer);
        if (writer == null) {
            return;
        }
        CitadelModelVertices vertices = this.coo$vertices;
        if (vertices == null || !vertices.matches(this.cubeList)) {
            try {
                vertices = CitadelModelVertices.capture(this.cubeList, (identity, recorder) -> this.doRender(identity, recorder, 0, 0, -1));
            } catch (RuntimeException exception) {
                vertices = CitadelModelVertices.empty(this.cubeList);
            }
            this.coo$vertices = vertices;
        }
        if (!vertices.isDrawable()) {
            return;
        }
        vertices.emit(pose, writer, light, overlay, color);
        ci.cancel();
    }
}
