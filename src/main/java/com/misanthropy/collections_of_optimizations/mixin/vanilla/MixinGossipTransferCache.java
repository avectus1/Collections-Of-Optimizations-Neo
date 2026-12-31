package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.google.common.collect.Sets;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.gossip.GossipContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * When villagers gossip, the one telling flattens all its gossip into a fresh list with running weights and picks from
 * it, every time, though its gossip rarely changes between two talks. Keep the flattened list and weights until its
 * gossip changes. The same list in the same order with the same random draws picks the same gossip.
 */
@Mixin(GossipContainer.class)
public abstract class MixinGossipTransferCache {
    @Unique
    private List<Object> coo$entries;
    @Unique
    private int[] coo$weights;
    @Unique
    private int coo$total;

    @Shadow
    private java.util.stream.Stream<?> unpack() {
        throw new AssertionError();
    }

    @Inject(method = "selectGossipsForTransfer", at = @At("HEAD"), cancellable = true)
    private void coo$cachedSelection(RandomSource random, int amount, CallbackInfoReturnable<Collection<?>> cir) {
        if (!CoOConfig.vanillaGossipTransferCache) {
            return;
        }
        List<Object> list = this.coo$entries;
        if (list == null) {
            @SuppressWarnings("unchecked")
            List<Object> unpacked = (List<Object>) (List<?>) this.unpack().toList();
            list = unpacked;
            int[] weights = new int[list.size()];
            int total = 0;
            for (int j = 0; j < list.size(); j++) {
                total += Math.abs(((GossipEntryAccessor) list.get(j)).coo$weightedValue());
                weights[j] = total - 1;
            }
            this.coo$entries = list;
            this.coo$weights = weights;
            this.coo$total = total;
        }
        if (list.isEmpty()) {
            cir.setReturnValue(Collections.emptyList());
            return;
        }
        int[] weights = this.coo$weights;
        int total = this.coo$total;
        Set<Object> set = Sets.newIdentityHashSet();
        for (int n = 0; n < amount; n++) {
            int k = random.nextInt(total);
            int l = Arrays.binarySearch(weights, k);
            set.add(list.get(l < 0 ? -l - 1 : l));
        }
        cir.setReturnValue(set);
    }

    @Unique
    private void coo$changed() {
        this.coo$entries = null;
        this.coo$weights = null;
    }

    @Inject(method = {"decay", "update", "remove(Lnet/minecraft/world/entity/ai/gossip/GossipType;)V"}, at = @At("HEAD"))
    private void coo$changedA(CallbackInfo ci) {
        this.coo$changed();
    }

    @Inject(method = "add", at = @At("HEAD"))
    private void coo$changedAdd(UUID id, net.minecraft.world.entity.ai.gossip.GossipType type, int value, CallbackInfo ci) {
        this.coo$changed();
    }

    @Inject(method = "remove(Ljava/util/UUID;Lnet/minecraft/world/entity/ai/gossip/GossipType;)V", at = @At("HEAD"))
    private void coo$changedRemove(UUID id, net.minecraft.world.entity.ai.gossip.GossipType type, CallbackInfo ci) {
        this.coo$changed();
    }

    @Inject(method = "transferFrom", at = @At("HEAD"))
    private void coo$changedTransfer(GossipContainer from, RandomSource random, int amount, CallbackInfo ci) {
        this.coo$changed();
    }

    // Hands out the live maps; whoever gets them could change them.
    @Inject(method = "getGossipEntries", at = @At("HEAD"))
    private void coo$changedExposed(CallbackInfoReturnable<Map<UUID, ?>> cir) {
        this.coo$changed();
    }
}
