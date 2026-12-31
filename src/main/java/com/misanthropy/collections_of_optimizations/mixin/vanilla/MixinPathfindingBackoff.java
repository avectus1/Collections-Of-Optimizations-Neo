package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * A mob that is stuck (fenced in, in a hole, in a farm cell) and keeps asking for a path to the same place it can't
 * reach runs a full path search every few ticks, forever. After three failed searches in a row for the same target
 * without the mob moving a block, wait a little before searching again (10 ticks, then 20, 40, at most 80), still
 * answering "no path". Moving, a new target, or a path that reaches clears it.
 */
@Mixin(PathNavigation.class)
public abstract class MixinPathfindingBackoff {
    @Shadow
    @Final
    protected Mob mob;

    @Unique
    private long coo$failTarget;
    @Unique
    private long coo$failMobPos;
    @Unique
    private int coo$failures;
    @Unique
    private long coo$waitUntil;

    @WrapOperation(method = "createPath(Ljava/util/Set;IZIF)Lnet/minecraft/world/level/pathfinder/Path;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/pathfinder/PathFinder;findPath(Lnet/minecraft/world/level/PathNavigationRegion;Lnet/minecraft/world/entity/Mob;Ljava/util/Set;FIF)Lnet/minecraft/world/level/pathfinder/Path;"),
            require = 0)
    private Path coo$backOff(PathFinder finder, PathNavigationRegion region, Mob mob, Set<BlockPos> targets, float range, int accuracy, float multiplier, Operation<Path> original) {
        if (!CoOConfig.vanillaPathfindingBackoff || targets.isEmpty()) {
            return original.call(finder, region, mob, targets, range, accuracy, multiplier);
        }
        BlockPos target = targets.iterator().next();
        long mobPos = this.mob.blockPosition().asLong();
        long now = this.mob.level().getGameTime();
        boolean sameSpot = this.coo$failures > 0 && mobPos == this.coo$failMobPos
                && BlockPos.of(this.coo$failTarget).distSqr(target) <= 6.25;
        if (sameSpot && now < this.coo$waitUntil && now >= this.coo$waitUntil - 80) {
            return null;
        }
        Path path = original.call(finder, region, mob, targets, range, accuracy, multiplier);
        if (path != null && path.canReach()) {
            this.coo$failures = 0;
            this.coo$waitUntil = 0;
        } else {
            if (sameSpot) {
                this.coo$failures++;
            } else {
                this.coo$failures = 1;
                this.coo$failTarget = target.asLong();
                this.coo$failMobPos = mobPos;
            }
            if (this.coo$failures >= 3) {
                this.coo$waitUntil = now + Math.min(80, 10 << Math.min(3, this.coo$failures - 3));
            }
        }
        return path;
    }
}
