package com.misanthropy.collections_of_optimizations.mixin.deeperdarker;

import com.kyanite.deeperdarker.DeeperDarkerEvents;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.BlockEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Deeper and Darker's block break handler only does something for crystallized amber, ice lilies and ancient vases,
 * but looks up the enchantment registry and the player's silk touch level for every block anyone breaks first.
 */
@Mixin(value = DeeperDarkerEvents.class, remap = false)
public abstract class MixinDDBreakEventEarlyOut {
    @Inject(method = "breakEvent", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$notOurs(BlockEvent.BreakEvent event, CallbackInfo ci) {
        if (!CoOConfig.deeperdarkerLeanBreakEvent) {
            return;
        }
        BlockState state = event.getState();
        if (state != null && !state.is(DDBlocks.CRYSTALLIZED_AMBER) && !state.is(DDBlocks.ICE_LILY) && !state.is(DDBlocks.ANCIENT_VASE)) {
            ci.cancel();
        }
    }
}
