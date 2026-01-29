package com.YOURNAME.AdminPermMod.Storage;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Tracks players who have fly mode enabled
 */
public class FlyStorage {

    private static final Set<UUID> flyingPlayers = new HashSet<>();

    public static boolean isFlying(UUID playerUuid) {
        return flyingPlayers.contains(playerUuid);
    }

    public static void setFlying(UUID playerUuid, boolean flying) {
        if (flying) {
            flyingPlayers.add(playerUuid);
        } else {
            flyingPlayers.remove(playerUuid);
        }
    }

    public static boolean toggleFlying(UUID playerUuid) {
        if (flyingPlayers.contains(playerUuid)) {
            flyingPlayers.remove(playerUuid);
            return false;
        } else {
            flyingPlayers.add(playerUuid);
            return true;
        }
    }

    public static void clearAll() {
        flyingPlayers.clear();
    }
}
