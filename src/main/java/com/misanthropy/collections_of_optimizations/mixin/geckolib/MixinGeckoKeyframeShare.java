package com.misanthropy.collections_of_optimizations.mixin.geckolib;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.GeckoKeyframeShare;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import software.bernie.geckolib.animation.keyframe.Keyframe;
import software.bernie.geckolib.loading.json.typeadapter.BakedAnimationsAdapter;
import software.bernie.geckolib.loading.math.MathValue;

/**
 * GeckoLib reads every keyframe of every animation file into three keyframe objects (x, y, z), each with its own
 * empty easing list, even when they repeat ones already loaded. Keep one copy of each equal keyframe instead.
 */
@Mixin(value = BakedAnimationsAdapter.class, remap = false)
public abstract class MixinGeckoKeyframeShare {

    @ModifyExpressionValue(
            method = "buildKeyframeStack",
            at = @At(value = "NEW", target = "software/bernie/geckolib/animation/keyframe/Keyframe"),
            require = 0
    )
    private Keyframe<MathValue> coo$shareKeyframe(Keyframe<MathValue> made) {
        return CoOConfig.geckolibShareAnimationData ? GeckoKeyframeShare.share(made) : made;
    }
}
