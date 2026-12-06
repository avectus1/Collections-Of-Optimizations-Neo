package com.misanthropy.collections_of_optimizations.core;

import com.github.alexthe666.citadel.client.event.EventGetFluidRenderType;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.bus.api.EventListener;
import net.neoforged.neoforge.common.NeoForge;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * Decides whether Citadel's fluid render type event has to be posted for a fluid. Nobody listening: never. Only
 * Alex's Mobs listening (it only ever changes lava, and only with Lava Vision): only for lava. Anything else, or
 * anything this cannot recognise: always, exactly as Citadel does.
 */
public final class CitadelFluidRenderGate {
    private static final int UNKNOWN = 0;
    private static final int NONE = 1;
    private static final int LAVA_ONLY = 2;
    private static final int ALWAYS = 3;

    private static Method getListenerList;
    private static Method getListeners;
    private static boolean broken;
    private static final long RECHECK_NANOS = 1_000_000_000L;
    private static Object seen;
    private static volatile long checkedAt;
    private static volatile int mode = UNKNOWN;

    private CitadelFluidRenderGate() {
    }

    public static boolean needsEvent(FluidState state) {
        int current = mode();
        if (current == NONE) {
            return false;
        }
        if (current == LAVA_ONLY) {
            return state.is(FluidTags.LAVA);
        }
        return true;
    }

    private static int mode() {
        long now = System.nanoTime();
        if (now - checkedAt < RECHECK_NANOS && mode != UNKNOWN) {
            return mode;
        }
        return refresh(now);
    }

    private static synchronized int refresh(long now) {
        if (now - checkedAt < RECHECK_NANOS && mode != UNKNOWN) {
            return mode;
        }
        EventListener[] listeners = listeners();
        int result;
        if (listeners == null) {
            result = ALWAYS;
        } else if (listeners == seen) {
            result = mode;
        } else {
            result = listeners.length == 0 ? NONE : LAVA_ONLY;
            for (EventListener listener : listeners) {
                if (!isAlexsMobs(listener)) {
                    result = ALWAYS;
                    break;
                }
            }
            seen = listeners;
        }
        mode = result;
        checkedAt = now;
        return result;
    }

    private static EventListener[] listeners() {
        if (broken) {
            return null;
        }
        try {
            Object bus = NeoForge.EVENT_BUS;
            if (getListenerList == null) {
                getListenerList = bus.getClass().getDeclaredMethod("getListenerList", Class.class);
                getListenerList.setAccessible(true);
            }
            Object list = getListenerList.invoke(bus, EventGetFluidRenderType.class);
            if (getListeners == null) {
                getListeners = list.getClass().getMethod("getListeners");
            }
            return (EventListener[]) getListeners.invoke(list);
        } catch (Throwable throwable) {
            broken = true;
            return null;
        }
    }

    private static boolean isAlexsMobs(EventListener listener) {
        if (String.valueOf(listener).contains("alexthe666.alexsmobs")) {
            return true;
        }
        // Unwrapped generated listeners only name the method; the instance they call into is in one of their fields.
        try {
            for (Field field : listener.getClass().getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.getType().isPrimitive()) {
                    continue;
                }
                field.setAccessible(true);
                Object value = field.get(listener);
                if (value != null && value.getClass().getName().startsWith("com.github.alexthe666.alexsmobs.")) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }
}
