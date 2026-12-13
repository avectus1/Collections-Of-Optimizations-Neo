package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.misanthropy.collections_of_optimizations.core.LanternLod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** While meshing, chains above a far lantern stay in the mesh, since nothing swings them there. */
@Pseudo
@Mixin(targets = "dev.rilith.swinginglanterns.client.util.ClientLanternChainHelper", remap = false)
public abstract class MixinLanternChainHelperLod {

    @Inject(method = "shouldHideChainCached(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, require = 0)
    private static void coo$keepFarChainCached(BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && coo$far(pos.getX(), pos.getZ())) cir.setReturnValue(false);
    }

    @Inject(method = "shouldHideChain(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, require = 0)
    private static void coo$keepFarChain(BlockGetter level, BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && coo$far(pos.getX(), pos.getZ())) cir.setReturnValue(false);
    }

    @Inject(method = "shouldHideChain(Lnet/minecraft/world/level/BlockGetter;IIILnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, require = 0)
    private static void coo$keepFarChainXyz(BlockGetter level, int x, int y, int z, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && coo$far(x, z)) cir.setReturnValue(false);
    }

    @Inject(method = "freeChainTerrainState(IIILnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/level/block/state/BlockState;",
            at = @At("RETURN"), cancellable = true, require = 0)
    private static void coo$keepFarFreeChain(int x, int y, int z, BlockState state, CallbackInfoReturnable<BlockState> cir) {
        if (cir.getReturnValue() == state || !LanternLod.meshing() || !LanternLod.enabled()) return;
        boolean far = LanternLod.far(x, z);
        LanternLod.recordMeshed(new BlockPos(x, y, z), far);
        if (far) cir.setReturnValue(state);
    }

    private static boolean coo$far(int x, int z) {
        return LanternLod.meshing() && LanternLod.enabled() && LanternLod.far(x, z);
    }
}
