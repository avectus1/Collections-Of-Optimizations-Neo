package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.MeshData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A renderer that draws by itself while it is being recorded can't be replayed. */
@Mixin(BufferUploader.class)
public abstract class MixinMeshReuseDrawWatch {
    @Inject(method = {"drawWithShader", "draw"}, at = @At("HEAD"), require = 0)
    private static void coo$watchDirectDraw(MeshData mesh, CallbackInfo ci) {
        if (MeshReuse.recording()) {
            MeshReuse.directDraw();
        }
    }
}
