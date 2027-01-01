package com.misanthropy.collections_of_optimizations.mixin.enderscape;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.penumbra.enderscape.registry.sound.EnderscapeSoundTypeOverrides;
import net.penumbra.enderscape.sound.SoundTypeOverride;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

/**
 * The same sound type cache for the Enderscape backport (net.penumbra package): it checks every block's sound (each
 * footstep, place, break, fall) against a plain list of "no override" states that keeps growing, scanning it from
 * the start, and shares an unsynchronised map between the server and render threads. One concurrent lookup per state
 * instead, with the same answers.
 */
@Pseudo
@Mixin(value = EnderscapeSoundTypeOverrides.class, remap = false)
public abstract class MixinEnderscapeBackportSoundTypeCache {
    @Shadow
    @Final
    public static List<SoundTypeOverride> SOUND_TYPE_OVERRIDES;

    @Unique
    private static final ConcurrentHashMap<BlockState, Optional<SoundType>> coo$RESULTS = new ConcurrentHashMap<>();

    /**
     * @author collections_of_optimizations
     * @reason constant-time cached lookup, same results
     */
    @Overwrite
    public static Optional<SoundType> getSoundType(BlockState state) {
        Optional<SoundType> cached = coo$RESULTS.get(state);
        if (cached != null) {
            return cached;
        }
        Optional<SoundType> result = Optional.empty();
        for (SoundTypeOverride override : SOUND_TYPE_OVERRIDES) {
            if (override.applies(state)) {
                result = Optional.ofNullable(override.getSoundType());
                break;
            }
        }
        if (CoOConfig.enderscapeSoundTypeCache) {
            coo$RESULTS.put(state, result);
        }
        return result;
    }
}
