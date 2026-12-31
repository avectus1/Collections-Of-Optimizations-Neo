package com.misanthropy.collections_of_optimizations.core;

import com.google.common.collect.MapMaker;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.server.level.ServerPlayer;

/**
 * What Soulslike Weaponry last sent a player for one of its bars, so an unchanged value is not sent again every tick.
 * Sent again anyway after a dimension change (the client makes a new player then) and every five seconds.
 */
public final class SoulsSyncMemo {
    private static final long RESEND_TICKS = 100;

    private final Map<ServerPlayer, Object[]> last = new MapMaker().weakKeys().makeMap();

    /** True when these values were already sent to this player and nothing calls for sending them again. */
    public boolean unchanged(ServerPlayer player, List<Object> values) {
        long now = player.serverLevel().getGameTime();
        Object[] previous = this.last.get(player);
        if (previous != null && previous[0] == player.level() && Objects.equals(previous[1], values)
                && now - (long) previous[2] < RESEND_TICKS && now >= (long) previous[2]) {
            return true;
        }
        this.last.put(player, new Object[]{player.level(), values, now});
        return false;
    }
}
