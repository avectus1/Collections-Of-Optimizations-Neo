package com.misanthropy.collections_of_optimizations.mixin.xaerolib;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.XaeroConfigFrame;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.IdentityHashMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xaero.lib.client.config.ClientConfigManager;
import xaero.lib.common.config.option.ConfigOption;
import xaero.lib.common.config.profile.ConfigProfile;

/**
 * Xaero's minimap and world map ask their config for the effective value of an option thousands of times
 * per frame, and every ask walks the value redirectors, the server enforcement check, the synced server
 * config and the profile table. Within one rendered frame the answer cannot change, so the render thread
 * remembers each answer (per profile asked about) until the next frame starts. The current profile is
 * also looked up once per frame; a profile switch is noticed on the next frame.
 */
@Mixin(value = ClientConfigManager.class, remap = false)
public abstract class MixinClientConfigFrameMemo {
    @Unique
    private static final Object COO$NULL = new Object();

    @Unique
    private final IdentityHashMap<ConfigProfile, IdentityHashMap<ConfigOption<?>, Object>> coo$answers = new IdentityHashMap<>();

    @Unique
    private int coo$frame = -1;

    @Unique
    private ConfigProfile coo$current;

    @Unique
    private int coo$currentFrame = -1;

    @Unique
    private IdentityHashMap<ConfigOption<?>, Object> coo$forFrame(ConfigProfile profile) {
        int frame = XaeroConfigFrame.frame;
        if (frame != this.coo$frame) {
            this.coo$answers.clear();
            this.coo$frame = frame;
        }
        return this.coo$answers.computeIfAbsent(profile, p -> new IdentityHashMap<>());
    }

    @Inject(method = "getCurrentProfile", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$currentFromFrame(CallbackInfoReturnable<ConfigProfile> cir) {
        if (CoOConfig.xaerolibFrameConfigMemo && this.coo$currentFrame == XaeroConfigFrame.frame && this.coo$current != null
                && RenderSystem.isOnRenderThread()) {
            cir.setReturnValue(this.coo$current);
        }
    }

    @Inject(method = "getCurrentProfile", at = @At("RETURN"), require = 0)
    private void coo$rememberCurrent(CallbackInfoReturnable<ConfigProfile> cir) {
        if (CoOConfig.xaerolibFrameConfigMemo && RenderSystem.isOnRenderThread()) {
            this.coo$current = cir.getReturnValue();
            this.coo$currentFrame = XaeroConfigFrame.frame;
        }
    }

    @Inject(method = "getEffective(Lxaero/lib/common/config/profile/ConfigProfile;Lxaero/lib/common/config/option/ConfigOption;)Ljava/lang/Object;",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$answerFromFrame(ConfigProfile profile, ConfigOption<?> option, CallbackInfoReturnable<Object> cir) {
        if (!CoOConfig.xaerolibFrameConfigMemo || !RenderSystem.isOnRenderThread()) {
            return;
        }
        Object known = this.coo$forFrame(profile).get(option);
        if (known != null) {
            cir.setReturnValue(known == COO$NULL ? null : known);
        }
    }

    @Inject(method = "getEffective(Lxaero/lib/common/config/profile/ConfigProfile;Lxaero/lib/common/config/option/ConfigOption;)Ljava/lang/Object;",
            at = @At("RETURN"), require = 0)
    private void coo$rememberForFrame(ConfigProfile profile, ConfigOption<?> option, CallbackInfoReturnable<Object> cir) {
        if (CoOConfig.xaerolibFrameConfigMemo && RenderSystem.isOnRenderThread()) {
            Object value = cir.getReturnValue();
            this.coo$forFrame(profile).put(option, value == null ? COO$NULL : value);
        }
    }
}
