package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.misanthropy.collections_of_optimizations.core.RingEarlyAnswer;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Answers "is this chunk a stronghold (ring) chunk?" before the whole ring list is ready, see {@link RingEarlyAnswer}.
 * Ported from Collections of Optimizations 6.0.12.
 */
@Mixin(value = ConcentricRingsStructurePlacement.class, remap = false)
public abstract class MixinRingEarlyPlacement {

    @Inject(method = "isPlacementChunk", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$answerEarly(ChunkGeneratorStructureState state, int x, int z, CallbackInfoReturnable<Boolean> cir) {
        if (!RingEarlyAnswer.enabled() || !(state instanceof RingEarlyAnswer.Source source)) {
            return;
        }
        RingEarlyAnswer early = source.coo$ringEarly((ConcentricRingsStructurePlacement) (Object) this);
        if (early == null) {
            return;
        }
        if (early.done()) {
            early.audit(x, z);
            return;
        }
        cir.setReturnValue(early.contains(x, z));
    }
}
