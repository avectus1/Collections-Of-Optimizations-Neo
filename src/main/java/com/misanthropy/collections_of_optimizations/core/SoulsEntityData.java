package com.misanthropy.collections_of_optimizations.core;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads Soulslike Weaponry's per-entity data without creating it. The mod keeps it in a field it adds to Entity
 * (NeoForge already has a field of the same name, so Mixin renames the mod's); its getter creates an empty tag on
 * the first call, which then gets saved with the entity.
 */
public final class SoulsEntityData {
    private static final Logger LOGGER = LoggerFactory.getLogger("CoO");
    private static volatile boolean resolved;
    private static VarHandle field;

    private SoulsEntityData() {
    }

    /** True when the field was found; when false, callers leave Soulslike Weaponry alone. */
    public static boolean available(Entity sample) {
        if (!resolved) {
            resolve(sample);
        }
        return field != null;
    }

    /** The entity's data, or null when it has none yet. Only call when {@link #available(Entity)}. */
    @Nullable
    public static CompoundTag peek(Entity entity) {
        return (CompoundTag) field.get(entity);
    }

    private static synchronized void resolve(Entity sample) {
        if (resolved) {
            return;
        }
        try {
            // Ask the mod for this entity's tag (creating it, as the mod would anyway) and find the field holding
            // that very tag; nothing else on Entity holds the same object.
            Object tag = ((net.soulsweaponry.entitydata.IEntityDataSaver) sample).soulsweapons$getData();
            Field found = null;
            for (Field f : Entity.class.getDeclaredFields()) {
                if (f.getType() != CompoundTag.class || Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                f.setAccessible(true);
                if (f.get(sample) == tag) {
                    if (found != null) {
                        found = null;
                        break;
                    }
                    found = f;
                }
            }
            if (found != null) {
                field = MethodHandles.privateLookupIn(Entity.class, MethodHandles.lookup()).unreflectVarHandle(found);
                LOGGER.info("Soulslike Weaponry entity data field: {}", found.getName());
            } else {
                LOGGER.info("Soulslike Weaponry entity data field not found; leaving its per-tick data reads as they are");
            }
        } catch (Throwable t) {
            LOGGER.info("Soulslike Weaponry entity data field not usable: {}", t.toString());
            field = null;
        }
        resolved = true;
    }
}
