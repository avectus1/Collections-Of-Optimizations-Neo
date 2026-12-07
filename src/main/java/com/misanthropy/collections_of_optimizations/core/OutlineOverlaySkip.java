package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import net.neoforged.fml.ModList;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/**
 * Tracks whether anything was drawn into the glowing outline target since it was last cleared.
 * Everything that draws there (vanilla glowing, NeoForge custom outlines, the outline shader) binds it with
 * bindWrite first, so if nothing did, the target is still fully transparent and copying it onto the screen
 * changes nothing. Never skips while an Iris shader pack is on.
 */
public final class OutlineOverlaySkip {
    private static boolean clearing;
    private static boolean untouched;

    private static boolean irisChecked;
    private static MethodHandle irisInUse;
    private static Object irisApi;

    private OutlineOverlaySkip() {
    }

    private static boolean isOutlineTarget(RenderTarget target) {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft != null && minecraft.levelRenderer != null && target == minecraft.levelRenderer.entityTarget();
    }

    public static void clearStart(RenderTarget target) {
        if (isOutlineTarget(target)) {
            clearing = true;
        }
    }

    public static void clearEnd(RenderTarget target, float clearAlpha) {
        if (isOutlineTarget(target)) {
            clearing = false;
            untouched = clearAlpha == 0.0F;
        }
    }

    public static void boundForWrite(RenderTarget target) {
        if (!clearing && untouched && isOutlineTarget(target)) {
            untouched = false;
        }
    }

    /** Called right before the outline target is copied onto the screen. */
    public static boolean skipCopy() {
        boolean skip = CoOConfig.vanillaSkipEmptyOutlineOverlay && untouched && !shaderPackInUse();
        untouched = false;
        return skip;
    }

    private static boolean shaderPackInUse() {
        if (!irisChecked) {
            irisChecked = true;
            if (ModList.get().isLoaded("iris") || ModList.get().isLoaded("oculus")) {
                try {
                    Class<?> api = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                    irisApi = api.getMethod("getInstance").invoke(null);
                    irisInUse = MethodHandles.publicLookup().findVirtual(api, "isShaderPackInUse", MethodType.methodType(boolean.class));
                } catch (Throwable t) {
                    // Iris is there but its api could not be reached: play it safe and never skip
                    irisInUse = null;
                    irisApi = Boolean.TRUE;
                }
            }
        }
        if (irisApi == null) {
            return false;
        }
        if (irisInUse == null) {
            return true;
        }
        try {
            return (boolean) irisInUse.invoke(irisApi);
        } catch (Throwable t) {
            return true;
        }
    }
}
