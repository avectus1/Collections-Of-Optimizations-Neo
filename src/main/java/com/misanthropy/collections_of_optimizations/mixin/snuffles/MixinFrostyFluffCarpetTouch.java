package com.misanthropy.collections_of_optimizations.mixin.snuffles;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * A frosty fluff carpet checks whether the entity walking on it is inside its touch box by collecting every entity
 * in that box and searching the list for it. Test the one entity's box directly; the result is the same
 * (spectators never get here, they don't touch blocks).
 */
@Pseudo
@Mixin(targets = "mod.schnappdragon.snuffles.common.block.FrostyFluffCarpetBlock", remap = false)
public abstract class MixinFrostyFluffCarpetTouch {
    @WrapOperation(method = "entityInside", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;"))
    private List<Entity> coo$leanCarpetTouch(Level level, Entity except, AABB box, Operation<List<Entity>> original, @Local(argsOnly = true) Entity entity) {
        if (!CoOConfig.snufflesLeanCarpetTouchCheck || entity == null || except != null || entity.isSpectator()) {
            return original.call(level, except, box);
        }
        return box.intersects(entity.getBoundingBox()) ? List.of(entity) : List.of();
    }
}
