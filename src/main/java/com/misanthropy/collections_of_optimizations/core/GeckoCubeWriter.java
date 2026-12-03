package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.caffeinemc.mods.sodium.api.util.ColorARGB;
import net.caffeinemc.mods.sodium.api.util.NormI8;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import net.caffeinemc.mods.sodium.api.vertex.format.common.EntityVertex;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.util.RenderUtil;

/**
 * Writes a whole GeckoLib cube into the buffer in one batch through Sodium's vertex writer, instead of one
 * addVertex call (and its per-attribute writes) per corner. Same transforms, normals (flat faces flipped towards the
 * camera like GeckoLib does), UVs, colour, light and overlay as GeoRenderer#renderCube and #createVerticesOfQuad.
 * Renderers that override createVerticesOfQuad keep their own path. Ported from Collections of Optimizations 6.0.12.
 */
public final class GeckoCubeWriter {
    private static final ClassValue<Boolean> OWN_QUADS = new ClassValue<>() {
        @Override
        protected Boolean computeValue(Class<?> type) {
            try {
                return type.getMethod("createVerticesOfQuad", GeoQuad.class, Matrix4f.class, Vector3f.class,
                        VertexConsumer.class, int.class, int.class, int.class).getDeclaringClass() != GeoRenderer.class;
            } catch (Throwable throwable) {
                return true;
            }
        }
    };

    private static final ThreadLocal<Vector3f[]> SCRATCH = ThreadLocal.withInitial(() -> new Vector3f[]{new Vector3f(), new Vector3f()});

    private GeckoCubeWriter() {
    }

    /** Called after the cube rotation is applied. True when the cube was written; false means draw it the normal way. */
    public static boolean render(Object renderer, PoseStack poseStack, GeoCube cube, VertexConsumer buffer,
                                 int packedLight, int packedOverlay, int colour) {
        if (!CoOConfig.geckolibFastCubeWrite || OWN_QUADS.get(renderer.getClass())) {
            return false;
        }
        VertexBufferWriter writer = VertexBufferWriter.tryOf(buffer);
        if (writer == null) {
            return false;
        }
        GeoQuad[] quads = cube.quads();
        int vertexCount = 0;
        for (GeoQuad quad : quads) {
            if (quad != null) {
                vertexCount += quad.vertices().length;
            }
        }
        if (vertexCount == 0) {
            return true;
        }
        Matrix3f normalMatrix = poseStack.last().normal();
        Matrix4f pose = poseStack.last().pose();
        int color = ColorARGB.toABGR(colour);
        Vector3f[] scratch = SCRATCH.get();
        Vector3f normal = scratch[0];
        Vector3f position = scratch[1];
        try (MemoryStack stack = MemoryStack.stackPush()) {
            long buffer0 = stack.nmalloc(64, vertexCount * EntityVertex.STRIDE);
            long ptr = buffer0;
            for (GeoQuad quad : quads) {
                if (quad == null) {
                    continue;
                }
                GeoVertex[] vertices = quad.vertices();
                normalMatrix.transform(normal.set(quad.normal()));
                if (RenderUtil.isFlatQuad(cube, quad) && vertices.length > 0
                        && !RenderUtil.isFacingCamera(normal, pose.transformPosition(vertices[0].position(), position))) {
                    normal.negate();
                }
                int packedNormal = NormI8.pack(normal);
                for (GeoVertex vertex : vertices) {
                    pose.transformPosition(vertex.position(), position);
                    EntityVertex.write(ptr, position.x(), position.y(), position.z(), color, vertex.texU(), vertex.texV(),
                            packedOverlay, packedLight, packedNormal);
                    ptr += EntityVertex.STRIDE;
                }
            }
            VertexBufferWriter.copyInto(writer, stack, buffer0, vertexCount, EntityVertex.FORMAT);
        }
        return true;
    }
}
