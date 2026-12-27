package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * On the server every block entity of every loaded chunk is visited each tick, even in chunks that are loaded but not
 * ticking blocks (most of them with a big view distance), only to be told no. Set those aside per chunk and hand them
 * back as soon as the chunk ticks again. A parked block entity was not going to tick anyway, so nothing is lost; they
 * may come back in a different order relative to other chunks' block entities.
 * <p>
 * Done by answering "removed" in vanilla's own loop for a block entity whose chunk is not ticking, after taking it
 * aside, so the loop and every other mod's hooks in it (Lithium's tickable-chunk cache and sleeping block entities)
 * stay as they are. Block entities without a position (Lithium's sleeping ones) are left alone.
 * Ported from Collections of Optimizations 6.0.12, rewritten for 1.21.1.
 */
@Mixin(value = Level.class, remap = false)
public abstract class MixinLevelServerBlockEntityPark {

    @Shadow
    @Final
    public boolean isClientSide;

    @Shadow
    @Final
    private List<TickingBlockEntity> pendingBlockEntityTickers;

    @Shadow
    public abstract boolean shouldTickBlocksAt(long chunkPos);

    @Unique
    private Long2ObjectOpenHashMap<ArrayList<TickingBlockEntity>> coo$parked;

    @Unique
    private int coo$sweepIn;

    @Unique
    private int coo$seenVersion;

    @Unique
    private int coo$recheckIn;

    @Inject(method = "tickBlockEntities", at = @At("HEAD"), require = 0)
    private void coo$unpark(CallbackInfo ci) {
        Long2ObjectOpenHashMap<ArrayList<TickingBlockEntity>> parked = this.coo$parked;
        if (parked == null || parked.isEmpty()) {
            return;
        }
        boolean all = !CoOConfig.vanillaParkServerBlockEntities;
        boolean sweep = --this.coo$sweepIn <= 0;
        if (sweep) {
            this.coo$sweepIn = 200;
        }
        // A parked chunk can only start ticking again when some chunk's ticking level crosses the line, so
        // between such changes there is nothing to find; still look once a second, in case of a missed change.
        int version = com.misanthropy.collections_of_optimizations.core.TickingChanges.VERSION.get();
        if (!all && !sweep && CoOConfig.vanillaUnparkOnTickingChange && com.misanthropy.collections_of_optimizations.core.TickingChanges.tracked && version == this.coo$seenVersion && --this.coo$recheckIn > 0) {
            return;
        }
        this.coo$seenVersion = version;
        this.coo$recheckIn = 20;
        ObjectIterator<Long2ObjectMap.Entry<ArrayList<TickingBlockEntity>>> it = parked.long2ObjectEntrySet().fastIterator();
        while (it.hasNext()) {
            Long2ObjectMap.Entry<ArrayList<TickingBlockEntity>> entry = it.next();
            ArrayList<TickingBlockEntity> list = entry.getValue();
            if (all || this.shouldTickBlocksAt(entry.getLongKey())) {
                // merged into the ticking list a few lines later by vanilla, before the loop runs
                this.pendingBlockEntityTickers.addAll(list);
                it.remove();
            } else if (sweep) {
                // chunks that unloaded while parked: their block entities are removed and must not be kept alive
                list.removeIf(TickingBlockEntity::isRemoved);
                if (list.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @WrapOperation(method = "tickBlockEntities", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/TickingBlockEntity;isRemoved()Z"))
    private boolean coo$parkIfDormant(TickingBlockEntity ticker, Operation<Boolean> original) {
        if (original.call(ticker)) {
            return true;
        }
        if (this.isClientSide || !CoOConfig.vanillaParkServerBlockEntities) {
            return false;
        }
        BlockPos pos = ticker.getPos();
        if (pos == null) {
            return false;
        }
        long chunk = ChunkPos.asLong(pos.getX() >> 4, pos.getZ() >> 4);
        if (this.shouldTickBlocksAt(chunk)) {
            return false;
        }
        if (this.coo$parked == null) {
            this.coo$parked = new Long2ObjectOpenHashMap<>();
        }
        this.coo$parked.computeIfAbsent(chunk, k -> new ArrayList<>()).add(ticker);
        // vanilla removes it from the ticking list; it is not marked removed and comes back with its chunk
        return true;
    }
}
