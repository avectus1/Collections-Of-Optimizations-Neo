package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.Map;

/**
 * Before every draw, vanilla hands all 12 bound textures to the shader as "Sampler0".."Sampler11", each a map write,
 * though a shader samples one to three of them and only reads the names it has. Skip the names the shader doesn't
 * have, and the ones that already hold the same texture.
 *
 * Only for vanilla's own shader class: subclasses (Veil's wrapper for its shader programs, Iris' shaders...) keep
 * their textures elsewhere and leave the sampler list empty, so skipping there left them with no texture at all.
 */
@Mixin(ShaderInstance.class)
public abstract class MixinShaderInstanceUnusedSamplers {
    @Shadow
    @Final
    private Map<String, Object> samplerMap;
    @Shadow
    @Final
    private List<String> samplerNames;

    @Unique
    private boolean[] coo$usedSamplers;
    @Unique
    private int coo$usedSamplersFrom = -1;

    @WrapOperation(method = "setDefaultUniforms", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ShaderInstance;setSampler(Ljava/lang/String;Ljava/lang/Object;)V"))
    private void coo$skipUnusedSampler(ShaderInstance shader, String name, Object texture, Operation<Void> original) {
        if (!CoOConfig.vanillaSkipUnusedShaderSamplers || shader.getClass() != ShaderInstance.class) {
            original.call(shader, name, texture);
            return;
        }
        int index = coo$samplerIndex(name);
        if (index < 0) {
            original.call(shader, name, texture);
            return;
        }
        boolean[] used = coo$usedSamplers;
        if (used == null || coo$usedSamplersFrom != samplerNames.size()) {
            used = new boolean[12];
            for (String sampler : samplerNames) {
                int i = coo$samplerIndex(sampler);
                if (i >= 0) used[i] = true;
            }
            coo$usedSamplers = used;
            coo$usedSamplersFrom = samplerNames.size();
        }
        if (!used[index] || java.util.Objects.equals(samplerMap.get(name), texture)) {
            return;
        }
        original.call(shader, name, texture);
    }

    /** 0..11 for "Sampler0".."Sampler11", otherwise -1. */
    @Unique
    private static int coo$samplerIndex(String name) {
        int length = name.length();
        if ((length != 8 && length != 9) || !name.startsWith("Sampler")) return -1;
        int value = 0;
        for (int i = 7; i < length; i++) {
            char c = name.charAt(i);
            if (c < '0' || c > '9') return -1;
            value = value * 10 + (c - '0');
        }
        return value < 12 ? value : -1;
    }
}
