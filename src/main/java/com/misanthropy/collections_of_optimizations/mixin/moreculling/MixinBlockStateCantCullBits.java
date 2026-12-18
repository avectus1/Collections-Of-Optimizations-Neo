package com.misanthropy.collections_of_optimizations.mixin.moreculling;

import com.misanthropy.collections_of_optimizations.core.MoreCullingCantCull;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/** Room on each block state for More Culling's stored "can't cull against" answers. */
@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class MixinBlockStateCantCullBits implements MoreCullingCantCull.Holder {
    @Unique
    private int coo$cantCullBits;

    @Override
    public int coo$cantCullBits() {
        return this.coo$cantCullBits;
    }

    @Override
    public void coo$cantCullBits(int bits) {
        this.coo$cantCullBits = bits;
    }
}
