package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockEntity.class)
public abstract class MixinBlockEntityMeshHolder implements MeshReuse.Holder {
    @Unique
    private MeshReuse.Cache coo$mesh;

    @Override
    public MeshReuse.Cache coo$meshCache(boolean create) {
        MeshReuse.Cache cache = this.coo$mesh;
        if (cache == null && create) {
            this.coo$mesh = cache = new MeshReuse.Cache();
        }
        return cache;
    }
}
