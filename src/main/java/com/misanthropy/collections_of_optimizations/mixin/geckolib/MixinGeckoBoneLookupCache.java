package com.misanthropy.collections_of_optimizations.mixin.geckolib;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * BakedGeoModel#getBone walks the whole bone tree by name on every call, and mods ask for their bones every frame for
 * every mob. Remember each bone found, per model. A name that is not found is not remembered, so a bone a mod adds
 * later is still found. Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = BakedGeoModel.class, remap = false)
public abstract class MixinGeckoBoneLookupCache {

    @Unique
    private volatile Map<String, Optional<GeoBone>> coo$bones;

    @WrapMethod(method = "getBone", require = 0)
    private Optional<GeoBone> coo$cachedBone(String name, Operation<Optional<GeoBone>> original) {
        if (!CoOConfig.geckolibCacheBoneLookup || name == null) {
            return original.call(name);
        }
        Map<String, Optional<GeoBone>> bones = this.coo$bones;
        if (bones == null) {
            bones = new ConcurrentHashMap<>();
            this.coo$bones = bones;
        }
        Optional<GeoBone> found = bones.get(name);
        if (found == null) {
            found = original.call(name);
            if (found.isPresent()) {
                bones.put(name, found);
            }
        }
        return found;
    }
}
