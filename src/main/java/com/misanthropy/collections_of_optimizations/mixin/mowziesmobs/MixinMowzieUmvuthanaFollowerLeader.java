package com.misanthropy.collections_of_optimizations.mixin.mowziesmobs;

import com.bobmowzie.mowziesmobs.server.entity.umvuthana.EntityUmvuthanaFollower;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * A follower without its leader looks for it every tick by listing every entity of the leader's class within 32
 * blocks and comparing ids. On the server, look the id up directly and keep it under the same rules: the leader's
 * class, and its box touching the same 32 block area.
 */
@Mixin(value = EntityUmvuthanaFollower.class, remap = false)
public abstract class MixinMowzieUmvuthanaFollowerLeader {
    @Shadow
    @Final
    private Class<? extends LivingEntity> leaderClass;

    @Shadow
    public abstract Optional<UUID> getLeaderUUID();

    @Inject(method = "getLeader", at = @At("HEAD"), cancellable = true)
    private void coo$leaderById(CallbackInfoReturnable<LivingEntity> cir) {
        Entity self = (Entity) (Object) this;
        if (!CoOConfig.mowziesmobsLeaderById || !(self.level() instanceof ServerLevel level)) {
            return;
        }
        Optional<UUID> uuid = this.getLeaderUUID();
        if (uuid.isEmpty()) {
            cir.setReturnValue(null);
            return;
        }
        Entity leader = level.getEntity(uuid.get());
        cir.setReturnValue(this.leaderClass.isInstance(leader) && leader.getBoundingBox().intersects(self.getBoundingBox().inflate(32.0, 32.0, 32.0))
                ? (LivingEntity) leader : null);
    }
}
