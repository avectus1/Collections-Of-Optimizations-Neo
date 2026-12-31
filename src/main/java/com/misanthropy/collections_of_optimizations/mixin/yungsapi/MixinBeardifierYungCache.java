package com.misanthropy.collections_of_optimizations.mixin.yungsapi;

import com.misanthropy.collections_of_optimizations.core.YungBeardCache;
import com.misanthropy.collections_of_optimizations.core.YungBeardHolder;
import net.minecraft.world.level.levelgen.Beardifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = Beardifier.class, remap = false)
public abstract class MixinBeardifierYungCache implements YungBeardHolder {
    @Unique
    private YungBeardCache coo$yungCache;

    @Override
    public YungBeardCache coo$yungCache() {
        return this.coo$yungCache;
    }

    @Override
    public void coo$setYungCache(YungBeardCache cache) {
        this.coo$yungCache = cache;
    }
}
