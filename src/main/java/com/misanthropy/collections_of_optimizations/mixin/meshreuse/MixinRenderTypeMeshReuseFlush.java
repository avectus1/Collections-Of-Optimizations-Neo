package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import com.mojang.blaze3d.vertex.MeshData;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;

/** Batches drawn by the buffer source go through RenderType#draw; those are not the renderer drawing by itself. */
@Mixin(RenderType.class)
public abstract class MixinRenderTypeMeshReuseFlush {
    @WrapMethod(method = "draw")
    private void coo$markFlush(MeshData mesh, Operation<Void> original) {
        if (!MeshReuse.recording()) {
            original.call(mesh);
            return;
        }
        MeshReuse.flushBegin();
        try {
            original.call(mesh);
        } finally {
            MeshReuse.flushEnd();
        }
    }
}
