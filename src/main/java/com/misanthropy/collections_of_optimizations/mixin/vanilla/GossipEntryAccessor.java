package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(targets = "net.minecraft.world.entity.ai.gossip.GossipContainer$GossipEntry")
public interface GossipEntryAccessor {
    @Invoker("weightedValue")
    int coo$weightedValue();
}
