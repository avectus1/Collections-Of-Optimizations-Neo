package com.misanthropy.collections_of_optimizations.core;

import com.bobmowzie.mowziesmobs.server.entity.MowzieEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;

/**
 * Mowzie's Mobs gives every animal five "flee from" goals and every villager four, one per Mowzie mob, and each one
 * searches the area around the mob on its own. One search for any Mowzie mob in the widest of those areas answers
 * all of them for that mob and tick when there is none.
 */
public final class MowzieThreatScan {
    /** Widest flee distance Mowzie uses (Naga, Frostmaw); its vertical reach is 3 like vanilla's. */
    public static final double REACH = 10.0;

    private static final ThreadLocal<MowzieThreatScan> LAST = ThreadLocal.withInitial(MowzieThreatScan::new);

    private Mob mob;
    private AABB box;
    private long time;
    private int ticks;
    private boolean none;

    private MowzieThreatScan() {
    }

    /** True when no Mowzie mob is within {@link #REACH} blocks (3 vertically) of the mob. */
    public static boolean noneNear(Mob mob) {
        MowzieThreatScan scan = LAST.get();
        AABB box = mob.getBoundingBox();
        long now = mob.level().getGameTime();
        if (scan.mob != mob || scan.box != box || scan.time != now || scan.ticks != mob.tickCount) {
            scan.none = mob.level().getEntitiesOfClass(MowzieEntity.class, box.inflate(REACH, 3.0, REACH), e -> true).isEmpty();
            scan.mob = mob;
            scan.box = box;
            scan.time = now;
            scan.ticks = mob.tickCount;
        }
        return scan.none;
    }
}
