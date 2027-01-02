package com.misanthropy.collections_of_optimizations.mixin.iris;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Every time Iris ends an entity batch (several times a frame) it adds up the memory of every buffer of every layer
 * only to pick how long unused buffers wait before being freed (10 s, or less above 1 GiB). Add it up every 32nd batch
 * instead; the pick reacts a few frames later, nothing else changes. The F3 figure still adds up every time.
 */
@Mixin(targets = "net.irisshaders.batchedentityrendering.impl.FullyBufferedMultiBufferSource", remap = false)
public abstract class MixinBatchedClearTimeSize {
    @Unique
    private long coo$size;
    @Unique
    private int coo$age = Integer.MAX_VALUE;

    @WrapOperation(method = "getTargetClearTime", at = @At(value = "INVOKE", target = "Lnet/irisshaders/batchedentityrendering/impl/FullyBufferedMultiBufferSource;getAllocatedSize()J"), require = 0)
    private long coo$recentSize(net.irisshaders.batchedentityrendering.impl.FullyBufferedMultiBufferSource self, Operation<Long> original) {
        if (!CoOConfig.irisSparseClearTimeSize) {
            return original.call(self);
        }
        if (this.coo$age >= 32) {
            this.coo$size = original.call(self);
            this.coo$age = 0;
        }
        this.coo$age++;
        return this.coo$size;
    }
}
