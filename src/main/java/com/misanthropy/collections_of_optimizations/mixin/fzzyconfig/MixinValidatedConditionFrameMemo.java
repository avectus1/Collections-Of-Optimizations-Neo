package com.misanthropy.collections_of_optimizations.mixin.fzzyconfig;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.XaeroConfigFrame;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

/**
 * A conditional fzzy_config setting runs every one of its conditions (each a supplier that reads other settings)
 * on every read. Subtle Effects reads them per ticker and per particle, many times a frame. On the render thread
 * the answer is kept until the next frame starts; other threads always ask fzzy_config.
 */
@Pseudo
@Mixin(targets = "me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedCondition", remap = false)
public abstract class MixinValidatedConditionFrameMemo {

    @Unique private int coo$frame = Integer.MIN_VALUE;
    @Unique private Object coo$value;

    @WrapMethod(method = "get()Ljava/lang/Object;")
    private Object coo$memoForFrame(Operation<Object> original) {
        if (!CoOConfig.fzzyconfigFrameConditionMemo || !RenderSystem.isOnRenderThread()) {
            return original.call();
        }
        int frame = XaeroConfigFrame.frame;
        if (frame == coo$frame) {
            return coo$value;
        }
        Object value = original.call();
        coo$value = value;
        coo$frame = frame;
        return value;
    }
}
