package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.EntityRendererSlot;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

/**
 * The renderer of an entity is looked up in the dispatcher's map several times per entity per frame (culling,
 * drawing, offsets). Remember it on the entity; a resource reload builds a new map, which throws every remembered
 * renderer away. Players are left alone, since theirs depends on the skin, and so are parts of multipart entities.
 *
 * What is remembered is the renderer the dispatcher actually returned, not the one in the map: mods change the answer
 * for some entities (Twilight Forest's Naga segments share the Naga's type but get their own renderer).
 */
@Mixin(value = EntityRenderDispatcher.class, priority = 1500)
public abstract class MixinEntityRenderDispatcherRendererCache {
    @Shadow
    private Map<EntityType<?>, EntityRenderer<?>> renderers;

    @Inject(method = "getRenderer", at = @At("HEAD"), cancellable = true)
    private <T extends Entity> void coo$cachedRenderer(T entity, CallbackInfoReturnable<EntityRenderer<? super T>> cir) {
        if (!CoOConfig.vanillaCacheEntityRenderers || entity instanceof AbstractClientPlayer || entity instanceof net.neoforged.neoforge.entity.PartEntity<?>) {
            return;
        }
        EntityRendererSlot slot = (EntityRendererSlot) entity;
        Map<EntityType<?>, EntityRenderer<?>> map = this.renderers;
        Object cached = slot.coo$cachedRenderer();
        if (cached != null && slot.coo$cachedRendererMap() == map) {
            @SuppressWarnings("unchecked")
            EntityRenderer<? super T> renderer = (EntityRenderer<? super T>) cached;
            cir.setReturnValue(renderer);
            return;
        }
    }

    @Inject(method = "getRenderer", at = @At("RETURN"))
    private <T extends Entity> void coo$rememberRenderer(T entity, CallbackInfoReturnable<EntityRenderer<? super T>> cir) {
        if (!CoOConfig.vanillaCacheEntityRenderers || entity instanceof AbstractClientPlayer || entity instanceof net.neoforged.neoforge.entity.PartEntity<?>) {
            return;
        }
        EntityRenderer<?> renderer = cir.getReturnValue();
        if (renderer != null) {
            ((EntityRendererSlot) entity).coo$cacheRenderer(renderer, this.renderers);
        }
    }
}
