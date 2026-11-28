package com.misanthropy.collections_of_optimizations.core;

import com.google.common.collect.ImmutableMap;
import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.npc.Villager;

/**
 * Optional tweak, off by default: smith villagers walk up to a damaged iron golem they can see during
 * their work hours and patch it up like a player with an iron ingot would. Reads the visible entity list
 * the villager brain already keeps, so it needs no new sensor or memory and costs nothing while off.
 */
public final class RepairIronGolemBehavior extends Behavior<Villager> {
    private static final float HEAL = 25.0F;
    private static final int HEAL_INTERVAL = 30;
    private static final double REACH_SQR = 3.0 * 3.0;
    private static final double GIVE_UP_SQR = 24.0 * 24.0;

    private IronGolem target;
    private long nextHeal;

    public RepairIronGolemBehavior() {
        super(ImmutableMap.of(
                MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES, MemoryStatus.VALUE_PRESENT,
                MemoryModuleType.WALK_TARGET, MemoryStatus.REGISTERED,
                MemoryModuleType.LOOK_TARGET, MemoryStatus.REGISTERED), 60, 600);
    }

    private static boolean needsRepair(IronGolem golem) {
        return golem.isAlive() && golem.getHealth() < golem.getMaxHealth();
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, Villager villager) {
        if (!CoOConfig.villagersRepairGolems || villager.isBaby()) {
            return false;
        }
        NearestVisibleLivingEntities visible = villager.getBrain()
                .getMemory(MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES).orElse(null);
        if (visible == null) {
            return false;
        }
        target = (IronGolem) visible.findClosest(e -> e instanceof IronGolem golem && needsRepair(golem)).orElse(null);
        return target != null;
    }

    @Override
    protected boolean canStillUse(ServerLevel level, Villager villager, long gameTime) {
        return CoOConfig.villagersRepairGolems && target != null && needsRepair(target)
                && target.level() == level && villager.distanceToSqr(target) < GIVE_UP_SQR;
    }

    @Override
    protected void start(ServerLevel level, Villager villager, long gameTime) {
        nextHeal = gameTime + HEAL_INTERVAL;
        BehaviorUtils.setWalkAndLookTargetMemories(villager, target, 0.5F, 2);
    }

    @Override
    protected void tick(ServerLevel level, Villager villager, long gameTime) {
        if (villager.distanceToSqr(target) > REACH_SQR) {
            if (gameTime % 10 == 0) {
                BehaviorUtils.setWalkAndLookTargetMemories(villager, target, 0.5F, 2);
            }
            return;
        }
        BehaviorUtils.lookAtEntity(villager, target);
        if (gameTime < nextHeal) {
            return;
        }
        nextHeal = gameTime + HEAL_INTERVAL;
        float before = target.getHealth();
        target.heal(HEAL);
        if (target.getHealth() != before) {
            villager.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
            float pitch = 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.2F;
            target.playSound(SoundEvents.IRON_GOLEM_REPAIR, 1.0F, pitch);
        }
    }

    @Override
    protected void stop(ServerLevel level, Villager villager, long gameTime) {
        target = null;
    }
}
