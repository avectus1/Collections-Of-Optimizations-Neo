package com.misanthropy.collections_of_optimizations.mixin.curios;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CurioPresenceCache;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.common.capability.CurioInventoryCapability;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.spongepowered.asm.mixin.Unique;
import top.theillusivec4.curios.Curios;
import java.util.Optional;

@Mixin(value = CurioInventoryCapability.class, remap = false)
public abstract class MixinCurioInventoryCapability {
    @Inject(method = "findFirstCurio(Lnet/minecraft/world/item/Item;)Ljava/util/Optional;", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$fastFindFirstMiss(Item item, CallbackInfoReturnable<Optional<SlotResult>> cir) {
        LivingEntity wearer = ((CurioInventoryCapability) (Object) this).getWearer();
        if (CoOConfig.curiosFastFindFirstMiss && wearer != null && !CurioPresenceCache.mayHaveEquipped(wearer, item)) {
            cir.setReturnValue(Optional.empty());
            return;
        }
        if (CoOConfig.curiosCacheItemKeys && item != null) {
            String key = COO$ITEM_KEYS.computeIfAbsent(item, i -> Curios.itemCacheKey(i.getDefaultInstance()));
            cir.setReturnValue(((CurioInventoryCapability) (Object) this).findFirstCurio(stack -> stack.getItem() == item, key));
        }
    }

    /** Curios' per-tick cache key of an item's default stack: its id plus every default component printed as text. */
    @Unique
    private static final Map<Item, String> COO$ITEM_KEYS = new ConcurrentHashMap<>();

    /**
     * findCurios(Item) prints the item's default stack into a cache key on every call, even when the answer is cached
     * for this tick (relics' HUD layers ask every frame). The default stack never changes in game, so print it once.
     * When the wearer surely has no such curio, answer the empty list right away, like findFirstCurio above.
     */
    @Inject(method = "findCurios(Lnet/minecraft/world/item/Item;)Ljava/util/List;", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$leanFindCurios(Item item, CallbackInfoReturnable<List<SlotResult>> cir) {
        if (CoOConfig.curiosFastFindFirstMiss) {
            LivingEntity wearer = ((CurioInventoryCapability) (Object) this).getWearer();
            if (wearer != null && !CurioPresenceCache.mayHaveEquipped(wearer, item)) {
                cir.setReturnValue(new ArrayList<>());
                return;
            }
        }
        if (CoOConfig.curiosCacheItemKeys && item != null) {
            String key = COO$ITEM_KEYS.computeIfAbsent(item, i -> Curios.itemCacheKey(i.getDefaultInstance()));
            cir.setReturnValue(((CurioInventoryCapability) (Object) this).findCurios(stack -> stack.getItem() == item, false, key));
        }
    }

    @Inject(method = "setCurios(Ljava/util/Map;)V", at = @At("RETURN"), require = 0)
    private void coo$invalidateOnSetCurios(Map<String, ICurioStacksHandler> curios, CallbackInfo ci) {
        CurioPresenceCache.invalidate(((CurioInventoryCapability) (Object) this).getWearer());
    }

    @Inject(method = "reset()V", at = @At("RETURN"), require = 0)
    private void coo$invalidateOnReset(CallbackInfo ci) {
        CurioPresenceCache.invalidate(((CurioInventoryCapability) (Object) this).getWearer());
    }
}
