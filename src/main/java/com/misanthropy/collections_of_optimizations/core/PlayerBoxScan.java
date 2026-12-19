package com.misanthropy.collections_of_optimizations.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

/**
 * Players in a box, from the level's player list instead of walking entity sections. Same filter as
 * Level.getEntitiesOfClass(Player.class, box): spectators left out, bounding boxes that intersect the box.
 * The order can differ from a section walk, so callers that care about order only use this for 0 or 1 hits.
 */
public final class PlayerBoxScan {
    private PlayerBoxScan() {
    }

    public static List<Player> playersIn(Level level, AABB box) {
        List<? extends Player> players = level.players();
        List<Player> found = null;
        for (int i = 0, size = players.size(); i < size; i++) {
            Player player = players.get(i);
            if (player == null || player.isSpectator() || !player.getBoundingBox().intersects(box)) {
                continue;
            }
            if (found == null) {
                found = new ArrayList<>(2);
            }
            found.add(player);
        }
        return found == null ? Collections.emptyList() : found;
    }
}
