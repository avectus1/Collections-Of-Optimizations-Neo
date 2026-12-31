package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.server.ai.MMPathNavigateGround;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mowzie's path shortcut sweeps a line toward each later node of the path, one after another, and the sweeps cover
 * mostly the same blocks; each block's path type (a check of the mob's whole footprint) was worked out again in every
 * sweep. Keep them for the length of one shortcut check; nothing changes the world in between.
 */
@Mixin(value = MMPathNavigateGround.class, remap = false)
public abstract class MixinMowzieShortcutPathTypes {
    @Unique
    private Long2ObjectOpenHashMap<PathType> coo$types;
    @Unique
    private boolean coo$inShortcut;

    @Inject(method = "tryShortcut", at = @At("HEAD"))
    private void coo$begin(CallbackInfoReturnable<Boolean> cir) {
        this.coo$inShortcut = CoOConfig.mowziesmobsShortcutPathTypes;
        if (this.coo$inShortcut) {
            if (this.coo$types == null) {
                this.coo$types = new Long2ObjectOpenHashMap<>();
            } else {
                this.coo$types.clear();
            }
        }
    }

    @Inject(method = "tryShortcut", at = @At("RETURN"))
    private void coo$end(CallbackInfoReturnable<Boolean> cir) {
        this.coo$inShortcut = false;
        if (this.coo$types != null && this.coo$types.size() > 4096) {
            this.coo$types = null;
        }
    }

    @Redirect(method = "sweep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/pathfinder/NodeEvaluator;getPathType(Lnet/minecraft/world/entity/Mob;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/pathfinder/PathType;", remap = true))
    private PathType coo$pathType(NodeEvaluator evaluator, Mob mob, BlockPos pos) {
        if (!this.coo$inShortcut) {
            return evaluator.getPathType(mob, pos);
        }
        long key = pos.asLong();
        PathType type = this.coo$types.get(key);
        if (type == null) {
            type = evaluator.getPathType(mob, pos);
            this.coo$types.put(key, type);
        }
        return type;
    }
}
