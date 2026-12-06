package com.misanthropy.collections_of_optimizations.mixin.majruszsdifficulty;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.MobCapLimitMemo;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.Mixin;

/**
 * The two redirects next to this one only cover the vanilla callers. Other mods ask for the mob cap too (ServerCore
 * does it once per category per chunk in its own spawn check), and each of those asks still dispatched a Majrusz's
 * Difficulty event. Wrapping the method itself (Majrusz's handler included) covers every caller on the server thread.
 */
@Mixin(value = MobCategory.class, remap = false)
public abstract class MixinMobCategoryLimitMemo {
    @WrapMethod(method = "getMaxInstancesPerChunk", require = 0)
    private int coo$memoEveryCaller(Operation<Integer> original) {
        if (!CoOConfig.majruszsdifficultySpawnLimitMemo) {
            return original.call();
        }
        return MobCapLimitMemo.memo((MobCategory) (Object) this, original::call);
    }
}
