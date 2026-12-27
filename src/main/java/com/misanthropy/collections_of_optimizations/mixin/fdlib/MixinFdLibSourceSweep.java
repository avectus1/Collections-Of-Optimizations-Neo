package com.misanthropy.collections_of_optimizations.mixin.fdlib;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.SoundEngineExecutor;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * FDLib asks OpenAL about every music source it streamed, on the render thread, every single frame, while the
 * sound thread is using OpenAL at the same time. The sweep now runs on the sound thread, a few times a second,
 * and only when there is something to sweep.
 */
@Pseudo
@Mixin(targets = "com.finderfeed.fdlib.systems.music.FDMusicSystem$StreamingSourcesBufferLengthCache", remap = false)
public abstract class MixinFdLibSourceSweep {
    @Shadow @Final public static ConcurrentHashMap<Integer, Float> sourceToProcessedBufferSecondLength;

    @Unique
    private static long coo$nextSweep;

    @Shadow
    public static void deleteFinishedSources(RenderFrameEvent.Post event) {
        throw new AssertionError();
    }

    @Inject(method = "deleteFinishedSources", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$sweepOnSoundThread(RenderFrameEvent.Post event, CallbackInfo ci) {
        if (!CoOConfig.fdlibSweepSourcesOnSoundThread) return;
        SoundEngineExecutor executor = ((SoundEngineExecutorAccessor) ((SoundManagerEngineAccessor) Minecraft.getInstance().getSoundManager()).coo$soundEngine()).coo$executor();
        if (executor.isSameThread()) return;
        ci.cancel();
        long now = Util.getMillis();
        if (now >= coo$nextSweep && !sourceToProcessedBufferSecondLength.isEmpty()) {
            coo$nextSweep = now + 250L;
            executor.execute(() -> deleteFinishedSources(event));
        }
    }
}
