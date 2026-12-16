package com.misanthropy.collections_of_optimizations.mixin.eternalstarlight;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

/**
 * Eternal Starlight's armor accessory layers ask, for every humanoid mob in view and every frame, which
 * accessories sit on its four armor pieces, and each ask streams the stack's accessory list into a new set.
 * A stack without the accessories component always gives an empty set, so return one without the stream.
 */
@Pseudo
@Mixin(targets = "cn.leolezury.eternalstarlight.common.util.ESAccessoryUtil", remap = false)
public abstract class MixinESAccessoryUtilEmptyStacks {

    @Unique private static DataComponentType<?> coo$accessories;

    @WrapMethod(method = "getAccessories(Lnet/minecraft/world/item/ItemStack;)Ljava/util/Set;")
    private static Set<?> coo$skipPlainStacks(ItemStack stack, Operation<Set<?>> original) {
        if (CoOConfig.eternalstarlightSkipPlainAccessoryStacks) {
            if (stack.isEmpty()) {
                return new HashSet<>();
            }
            DataComponentType<?> type = coo$accessories;
            if (type == null) {
                type = BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.fromNamespaceAndPath("eternal_starlight", "accessories"));
                coo$accessories = type;
            }
            if (type != null && !stack.has(type)) {
                return new HashSet<>();
            }
        }
        return original.call(stack);
    }
}
