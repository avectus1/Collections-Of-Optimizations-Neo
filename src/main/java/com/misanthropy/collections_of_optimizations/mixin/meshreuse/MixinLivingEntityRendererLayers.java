package com.misanthropy.collections_of_optimizations.mixin.meshreuse;

import com.misanthropy.collections_of_optimizations.core.MeshReuse;
import java.util.List;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRendererLayers implements MeshReuse.LivingRendererLayers {
    @Shadow @Final protected List<RenderLayer<?, ?>> layers;

    @Override
    public List<? extends RenderLayer<?, ?>> coo$layers() {
        return this.layers;
    }
}
