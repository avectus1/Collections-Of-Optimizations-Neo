package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.misanthropy.collections_of_optimizations.core.LanternLod;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hands the camera position to the chunk mesher threads for the lantern near/far decision. */
@Mixin(LevelRenderer.class)
public abstract class MixinLevelRendererLanternCamera {
    @Shadow
    private ClientLevel level;

    @Inject(method = "setupRender", at = @At("HEAD"), require = 0)
    private void coo$lanternCamera(Camera camera, Frustum frustum, boolean hasCapturedFrustum, boolean isSpectator, CallbackInfo ci) {
        Vec3 p = camera.getPosition();
        LanternLod.camera(this.level, p.x, p.z);
    }
}
