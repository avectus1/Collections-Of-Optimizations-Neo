package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.lang.reflect.Method;

/**
 * Server-side sleep for entities that lie still: dropped items, experience orbs, arrows stuck in a block and armor
 * stands. A sleeping entity skips its tick; each type keeps its own timers (despawn, pickup delay...) and wakes up when
 * it is moved (any new position or motion object), when the block at its feet or under it changes, when it catches
 * fire or touches a liquid, or when its own checks say so. Ported from Collections of Optimizations 6.0.12.
 */
public final class IdleEntities {

    /** Implemented on Entity by MixinEntityIdleState. */
    public interface State {
        Vec3 coo$idlePos();

        Vec3 coo$idleMotion();

        BlockState coo$idleFeet();

        BlockState coo$idleBelow();

        void coo$sleep(Vec3 pos, Vec3 motion, BlockState feet, BlockState below);

        /** True to skip this tick. Called by ServerLevel right before Entity#tick. */
        boolean coo$skipTick();

        boolean coo$mergeable();

        void coo$wake();
    }

    /** Floors whose block does nothing to an entity standing or landing on it. */
    private static final ClassValue<Boolean> PLAIN_FLOOR = new ClassValue<>() {
        @Override
        protected Boolean computeValue(Class<?> type) {
            for (Class<?> c = type; c != null && c != Block.class; c = c.getSuperclass()) {
                if (declares(c, "stepOn", Level.class, BlockPos.class, BlockState.class, Entity.class)
                        || declares(c, "updateEntityAfterFallOn", BlockGetter.class, Entity.class)) {
                    return false;
                }
            }
            return true;
        }
    };

    /** Items that run their own code every tick while dropped (NeoForge onEntityItemUpdate). */
    private static final ClassValue<Boolean> ITEM_UPDATE_HOOK = new ClassValue<>() {
        @Override
        protected Boolean computeValue(Class<?> type) {
            for (Class<?> c = type; c != null && c != Item.class && c != Object.class; c = c.getSuperclass()) {
                if (declares(c, "onEntityItemUpdate", ItemStack.class, ItemEntity.class)) {
                    return true;
                }
            }
            return false;
        }
    };

    private IdleEntities() {
    }

    private static boolean declares(Class<?> type, String name, Class<?>... params) {
        try {
            Method method = type.getDeclaredMethod(name, params);
            return !method.isBridge() && !method.isSynthetic();
        } catch (NoSuchMethodException e) {
            return false;
        } catch (RuntimeException | LinkageError e) {
            // could not look: treat it as its own logic and never put it to sleep
            return true;
        }
    }

    public static boolean asleep(Entity entity) {
        return ((State) entity).coo$idleFeet() != null;
    }

    public static boolean itemHasUpdateHook(Item item) {
        return ITEM_UPDATE_HOOK.get(item.getClass());
    }

    /** Nothing moved it and the block at its feet is the same. Identity checks: any setPos/setDeltaMovement makes new vectors. */
    public static boolean stillIdle(Entity entity) {
        State state = (State) entity;
        return entity.position() == state.coo$idlePos()
                && entity.getDeltaMovement() == state.coo$idleMotion()
                && entity.level().getBlockState(entity.blockPosition()) == state.coo$idleFeet();
    }

    /** Re-check of what was true when it fell asleep. */
    public static boolean settled(Entity entity, boolean grounded, boolean clear) {
        Level level = entity.level();
        AABB box = entity.getBoundingBox();
        if (entity.isOnFire() || level.containsAnyLiquid(box)) {
            return false;
        }
        if (level.getBlockState(entity.getBlockPosBelowThatAffectsMyMovement()) != ((State) entity).coo$idleBelow()) {
            return false;
        }
        if (grounded && level.noCollision(entity, box.move(0.0D, -0.001D, 0.0D))) {
            return false;
        }
        return !clear || level.noCollision(entity, box.deflate(1.0E-7D));
    }

    /**
     * Puts the entity to sleep if it lies still. grounded: must rest on a plain floor with air at its feet.
     * clear: must not overlap anything it could be pushed by. The box is shrunk by a hair so resting on a floor
     * (touching it) does not count; a full block's collision test is exact and would see a grown box as overlapping.
     */
    public static void trySleep(Entity entity, boolean grounded, boolean clear) {
        Level level = entity.level();
        if (level.isClientSide || entity.isRemoved() || entity.isPassenger() || entity.isVehicle() || entity.isOnFire()) {
            return;
        }
        Vec3 motion = entity.getDeltaMovement();
        if (grounded) {
            if (!entity.onGround() || motion.horizontalDistanceSqr() > 1.0E-5D || motion.y > 0.1D || motion.y < -0.2D) {
                return;
            }
        } else if (motion.lengthSqr() > 1.0E-5D) {
            return;
        }
        BlockState feet = level.getBlockState(entity.blockPosition());
        BlockState below = level.getBlockState(entity.getBlockPosBelowThatAffectsMyMovement());
        if (grounded && (!feet.isAir() || !PLAIN_FLOOR.get(below.getBlock().getClass()))) {
            return;
        }
        AABB box = entity.getBoundingBox();
        if (level.containsAnyLiquid(box)) {
            return;
        }
        if (grounded && level.noCollision(entity, box.move(0.0D, -0.001D, 0.0D))) {
            return;
        }
        if (clear && !level.noCollision(entity, box.deflate(1.0E-7D))) {
            return;
        }
        ((State) entity).coo$sleep(entity.position(), motion, feet, below);
    }
}
