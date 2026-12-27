package com.misanthropy.collections_of_optimizations.mixin.luminousbeasts;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.ConstantLocations;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * The Tree Ents' leaf checks (eighty block checks per tick while they have a target) and the boat handler (every
 * riding entity, both sides, every tick) parsed their tag name and looked the tag up on every check. Same tags.
 */
@Pseudo
@Mixin(targets = {
        "net.mcreator.luminousbeasts.procedures.TreeEntTick1Procedure",
        "net.mcreator.luminousbeasts.procedures.RareTreeEntTickProcedure",
        "net.mcreator.luminousbeasts.procedures.GildedEntOnEntityTickUpdateProcedure",
        "net.mcreator.luminousbeasts.procedures.IsInBoatProcedure"
}, remap = false)
public abstract class MixinLbProcedureTags {
    @Unique
    private static final ConcurrentHashMap<ResourceKey<?>, ConcurrentHashMap<ResourceLocation, TagKey<?>>> COO$TAGS = new ConcurrentHashMap<>();

    @Unique
    @SuppressWarnings("unchecked")
    private static <T> TagKey<T> coo$tag(ResourceKey<? extends Registry<T>> registry, ResourceLocation id) {
        return (TagKey<T>) COO$TAGS.computeIfAbsent(registry, r -> new ConcurrentHashMap<>()).computeIfAbsent(id, i -> TagKey.create(registry, i));
    }

    @Redirect(method = "execute", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/resources/ResourceLocation;parse(Ljava/lang/String;)Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation coo$reuseLocation(String id) {
        return CoOConfig.luminousbeastsCacheProcedureTags ? ConstantLocations.parse(id) : ResourceLocation.parse(id);
    }

    @Redirect(method = "execute", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/tags/BlockTags;create(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;"))
    private static TagKey<Block> coo$reuseBlockTag(ResourceLocation id) {
        return CoOConfig.luminousbeastsCacheProcedureTags ? coo$tag(Registries.BLOCK, id) : BlockTags.create(id);
    }

    @Redirect(method = "execute", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/tags/TagKey;create(Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;"))
    private static <T> TagKey<T> coo$reuseTag(ResourceKey<? extends Registry<T>> registry, ResourceLocation id) {
        return CoOConfig.luminousbeastsCacheProcedureTags ? coo$tag(registry, id) : TagKey.create(registry, id);
    }
}
