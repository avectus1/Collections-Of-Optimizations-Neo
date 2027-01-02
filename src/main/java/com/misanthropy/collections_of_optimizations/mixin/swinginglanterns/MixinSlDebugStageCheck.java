package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * On every render stage (about fifteen a frame) Swinging Lanterns looks up getStage by reflection and calls it, to see
 * whether the stage is an enum named AFTER_TRANSLUCENT_BLOCKS. On NeoForge 1.21.1 stages are not enums, so the answer
 * is always no. Work that out once per event class.
 */
@Mixin(targets = "dev.rilith.swinginglanterns.neoforge.client.SwingingLanternsNeoForgeClient", remap = false)
public abstract class MixinSlDebugStageCheck {
    @Unique
    private static final ClassValue<Boolean> COO$STAGE_CAN_MATCH = new ClassValue<>() {
        @Override
        protected Boolean computeValue(Class<?> type) {
            try {
                // An enum can only come back if the declared type is an enum, an interface, or a supertype of Enum.
                Class<?> stage = type.getMethod("getStage").getReturnType();
                return Enum.class.isAssignableFrom(stage) || stage.isInterface() || stage.isAssignableFrom(Enum.class);
            } catch (ReflectiveOperationException e) {
                return true;
            }
        }
    };

    @Inject(method = "shouldRenderWorldDebug", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$noEnumStages(RenderLevelStageEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (CoOConfig.swinginglanternsCheapDebugStageCheck && !COO$STAGE_CAN_MATCH.get(event.getClass())) {
            cir.setReturnValue(false);
        }
    }
}
