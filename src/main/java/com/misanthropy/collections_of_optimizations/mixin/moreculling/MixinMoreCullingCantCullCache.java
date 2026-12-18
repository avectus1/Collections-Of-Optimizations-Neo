package com.misanthropy.collections_of_optimizations.mixin.moreculling;

import ca.fxco.moreculling.api.blockstate.MoreStateCulling;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.MoreCullingCantCull;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * More Culling checks the neighbour's "don't cull" block tag for every face it meshes. That lookup walks from the
 * state to its block, holder and tag set, and costs about a tenth of chunk meshing. Keep the answer on the block
 * state per side instead; see {@link MoreCullingCantCull} for when stored answers go stale.
 */
@Pseudo
@Mixin(targets = "ca.fxco.moreculling.utils.CullingUtils", remap = false)
public abstract class MixinMoreCullingCantCullCache {

    @Redirect(method = "shouldDrawFace", require = 0, at = @At(value = "INVOKE",
            target = "Lca/fxco/moreculling/api/blockstate/MoreStateCulling;moreculling$cantCullAgainst(Lnet/minecraft/core/Direction;)Z"))
    private static boolean coo$cachedCantCull(MoreStateCulling state, Direction side) {
        if (!CoOConfig.morecullingCacheCantCull || side == null || !(state instanceof MoreCullingCantCull.Holder holder)) {
            return state.moreculling$cantCullAgainst(side);
        }
        int known = MoreCullingCantCull.get(holder, side.ordinal());
        if (known >= 0) {
            return known != 0;
        }
        boolean value = state.moreculling$cantCullAgainst(side);
        MoreCullingCantCull.put(holder, side.ordinal(), value);
        return value;
    }
}
