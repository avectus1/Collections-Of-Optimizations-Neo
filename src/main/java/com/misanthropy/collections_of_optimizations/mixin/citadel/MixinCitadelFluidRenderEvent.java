package com.misanthropy.collections_of_optimizations.mixin.citadel;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CitadelFluidRenderGate;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Citadel builds an event and posts it through the whole event bus every time the chunk builder asks which render
 * layer a fluid block goes in, so once per water block meshed. In this pack only Alex's Mobs listens, and it only ever
 * changes lava while you have Lava Vision. Post the event only for the fluids a listener can change; with any other
 * listener installed it is posted for every fluid as before.
 */
@Mixin(value = ItemBlockRenderTypes.class, priority = 1500, remap = false)
public abstract class MixinCitadelFluidRenderEvent {

    @TargetHandler(
            mixin = "com.github.alexthe666.citadel.mixin.client.ItemBlockRenderTypesMixin",
            name = "citadel_getFluidRenderLayer"
    )
    @WrapMethod(method = "@MixinSquared:Handler", require = 0)
    private static void coo$skipUnheardFluidRenderEvent(FluidState fluidState, CallbackInfoReturnable<RenderType> cir, Operation<Void> original) {
        if (!CoOConfig.citadelSkipNonLavaFluidRenderEvent || CitadelFluidRenderGate.needsEvent(fluidState)) {
            original.call(fluidState, cir);
        }
    }
}
