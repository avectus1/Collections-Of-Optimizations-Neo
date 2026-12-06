package com.misanthropy.collections_of_optimizations.mixin.undergarden;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.UgInfectionSyncState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import quek.undergarden.event.UthericInfectionEvents;
import quek.undergarden.registry.UGAttachments;

/**
 * Once a second, every living entity in every dimension sends its Utheric infection to every player tracking it,
 * even when it has never been infected. Almost every mob outside the Undergarden sits at zero forever, so this is a
 * steady stream of packets that change nothing (it showed up as the biggest Undergarden cost on the server thread).
 * A mob nobody has synced yet is already at zero on the client (the attachment's default), so once a "zero" packet
 * went out for an entity, further zero packets are skipped. Any infection, or the drop back to zero, is sent exactly
 * as before, every second.
 */
@Mixin(value = UthericInfectionEvents.class, remap = false)
public abstract class MixinUgInfectionSyncOnChange {
    @WrapOperation(method = "tickUthericInfection",
            at = @At(value = "INVOKE", target = "Lquek/undergarden/event/UthericInfectionEvents;sendInfectionSyncPacket(Lnet/minecraft/world/entity/Entity;)V"),
            require = 0)
    private static void coo$skipRepeatedClean(Entity entity, Operation<Void> original) {
        if (!CoOConfig.undergardenSkipCleanInfectionSync || !(entity instanceof UgInfectionSyncState state)) {
            original.call(entity);
            return;
        }
        double infection = entity.getData(UGAttachments.UTHERIC_INFECTION);
        float damage = entity.getData(UGAttachments.PREVIOUS_UTHERIC_INFECTION_DAMAGE);
        boolean clean = infection == 0.0D && damage == 0.0F;
        if (clean && state.coo$ugSentClean()) {
            return;
        }
        original.call(entity);
        state.coo$ugSetSentClean(clean);
    }
}
