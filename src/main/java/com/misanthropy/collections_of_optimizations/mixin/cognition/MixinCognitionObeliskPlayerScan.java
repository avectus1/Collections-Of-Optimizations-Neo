package com.misanthropy.collections_of_optimizations.mixin.cognition;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.PlayerBoxScan;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/** The obelisk looks for players with a memory tablet around it. With two or more the stock lookup runs, so the first match is the same one. Players are read from the level's player list instead of the entity sections. */
@Pseudo
@Mixin(targets = "com.cyanogen.cognition.block_entities.ExperienceObeliskEntity", remap = false)
public abstract class MixinCognitionObeliskPlayerScan {
    @SuppressWarnings({"rawtypes", "unchecked"})
    @WrapOperation(method = "checkAroundForMemorized", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getEntitiesOfClass(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;"))
    private List coo$leanPlayerScan(Level level, Class type, AABB box, Operation<List> original) {
        if (!CoOConfig.cognitionLeanPlayerScan || type != Player.class || level == null || box == null) {
            return original.call(level, type, box);
        }
        List found = PlayerBoxScan.playersIn(level, box);
        return found.size() > 1 ? original.call(level, type, box) : found;
    }
}
