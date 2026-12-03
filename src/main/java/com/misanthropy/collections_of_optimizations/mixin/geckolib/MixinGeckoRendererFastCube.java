package com.misanthropy.collections_of_optimizations.mixin.geckolib;

import com.misanthropy.collections_of_optimizations.core.GeckoCubeWriter;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.util.RenderUtil;

/**
 * Writes each GeckoLib cube in one batch through Sodium, see {@link GeckoCubeWriter}. When that path is off or not
 * possible this is GeckoLib 4.9.4's renderCube unchanged. Only loaded with Sodium.
 */
@Mixin(value = GeoRenderer.class, remap = false)
public interface MixinGeckoRendererFastCube {

    @Shadow
    void createVerticesOfQuad(GeoQuad quad, Matrix4f poseState, Vector3f normal, VertexConsumer buffer,
                              int packedLight, int packedOverlay, int colour);

    /**
     * @author avectus1
     * @reason write the whole cube in one batch when the buffer is a Sodium one
     */
    @Overwrite
    default void renderCube(PoseStack poseStack, GeoCube cube, VertexConsumer buffer, int packedLight, int packedOverlay,
                            int colour) {
        Vec3 rotation = cube.rotation();
        if (rotation.x() != 0 || rotation.y() != 0 || rotation.z() != 0) {
            RenderUtil.translateToPivotPoint(poseStack, cube);
            RenderUtil.rotateMatrixAroundCube(poseStack, cube);
            RenderUtil.translateAwayFromPivotPoint(poseStack, cube);
        }
        if (GeckoCubeWriter.render(this, poseStack, cube, buffer, packedLight, packedOverlay, colour)) {
            return;
        }
        Matrix3f normalisedPoseState = poseStack.last().normal();
        Matrix4f poseState = new Matrix4f(poseStack.last().pose());
        for (GeoQuad quad : cube.quads()) {
            if (quad == null) {
                continue;
            }
            Vector3f normal = normalisedPoseState.transform(new Vector3f(quad.normal()));
            if (RenderUtil.isFlatQuad(cube, quad)
                    && !RenderUtil.isFacingCamera(normal, poseState.transformPosition(new Vector3f(quad.vertices()[0].position())))) {
                normal.negate();
            }
            createVerticesOfQuad(quad, poseState, normal, buffer, packedLight, packedOverlay, colour);
        }
    }
}
