package com.misanthropy.collections_of_optimizations.mixin.hedgesbestiary;

import com.hedge.hedges_bestiary.blocks.EggBlockEntity;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Hedge's Bestiary eggs told the level their block changed on every server tick of the hatch countdown: a block
 * update and a block entity packet to every player tracking the chunk, and a chunk section rebuild on the client,
 * twenty times a second per egg, for data the client never reads. They also flagged themselves changed every
 * tick, which pokes the neighbours for comparators. Now only the chunk is marked as needing a save; the cracking
 * stages still show, since those go through the block state.
 */
@Pseudo
@Mixin(targets = "com.hedge.hedges_bestiary.blocks.EggBlockEntity", remap = false)
public abstract class MixinHBEggBlockSync {
    @Redirect(method = "tick", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"))
    private void coo$skipEggResync(Level level, BlockPos pos, BlockState oldState, BlockState newState, int flags) {
        if (!CoOConfig.hedgesbestiarySkipEggBlockSync) level.sendBlockUpdated(pos, oldState, newState, flags);
    }

    @Redirect(method = "tick", require = 0, at = @At(value = "INVOKE",
            target = "Lcom/hedge/hedges_bestiary/blocks/EggBlockEntity;setChanged()V"))
    private void coo$markEggChunkDirty(EggBlockEntity egg) {
        Level level = egg.getLevel();
        if (CoOConfig.hedgesbestiarySkipEggBlockSync && level != null) {
            level.blockEntityChanged(egg.getBlockPos());
        } else {
            egg.setChanged();
        }
    }
}
