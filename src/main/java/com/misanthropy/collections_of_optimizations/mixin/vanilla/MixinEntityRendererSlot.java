package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.EntityRendererSlot;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Entity.class)
public abstract class MixinEntityRendererSlot implements EntityRendererSlot {
    @Unique
    private Object coo$renderer;
    @Unique
    private Object coo$rendererMap;

    @Override
    public Object coo$cachedRenderer() {
        return coo$renderer;
    }

    @Override
    public Object coo$cachedRendererMap() {
        return coo$rendererMap;
    }

    @Override
    public void coo$cacheRenderer(Object renderer, Object map) {
        coo$renderer = renderer;
        coo$rendererMap = map;
    }
}
