package com.misanthropy.collections_of_optimizations.mixin.cataclysm;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Every Deepling, on the client, every tick: a collision check of its swimming or standing box, then a size refresh.
 * When it is already in that state and its size already matches, both only redo what is already there (same flag,
 * same size, same box), so skip the collision check. A size that differs from the plain one (Pehkui and the like)
 * always takes the normal path.
 */
@Pseudo
@Mixin(targets = "com.github.L_Ender.cataclysm.entity.Deepling.AbstractDeepling", remap = false)
public abstract class MixinCataclysmDeeplingSwimRefresh {
    @Shadow
    public abstract boolean getDeeplingSwim();

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;noCollision(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Z", ordinal = 0), require = 0, remap = true)
    private boolean coo$swimBranch(Level level, Entity self, AABB box, Operation<Boolean> original) {
        if (CoOConfig.cataclysmLeanDeeplingSwimRefresh && this.getDeeplingSwim() && coo$sizeSettled(self)) {
            return false;
        }
        return original.call(level, self, box);
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;noCollision(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Z", ordinal = 1), require = 0, remap = true)
    private boolean coo$walkBranch(Level level, Entity self, AABB box, Operation<Boolean> original) {
        if (CoOConfig.cataclysmLeanDeeplingSwimRefresh && !this.getDeeplingSwim() && coo$sizeSettled(self)) {
            return false;
        }
        return original.call(level, self, box);
    }

    @Unique
    private static boolean coo$sizeSettled(Entity entity) {
        EntityDimensions want = entity.getDimensions(entity.getPose());
        EntityDimensions have = ((MixinCataclysmEntityAccessor) entity).coo$dimensions();
        return have.width() == want.width() && have.height() == want.height() && have.fixed() == want.fixed()
                && entity.getEyeHeight() == want.eyeHeight();
    }
}
