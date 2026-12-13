package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.misanthropy.collections_of_optimizations.core.LanternLod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** While meshing, a far lantern keeps its full-size block model instead of being shrunk away for the swing renderer. */
@Pseudo
@Mixin(targets = "dev.rilith.swinginglanterns.client.util.ClientLanternRenderHelper", remap = false)
public abstract class MixinLanternRenderHelperLod {

    @Inject(method = "shouldRenderStaticLanternMicroscopically(Lnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, require = 0)
    private static void coo$farLanternFullSize(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) return;
        BlockPos pos = LanternLod.MESH_POS.get();
        if (pos == null || !LanternLod.enabled()) return;
        boolean far = LanternLod.far(pos.getX(), pos.getZ());
        LanternLod.recordMeshed(pos, far);
        if (far) cir.setReturnValue(false);
    }
}
