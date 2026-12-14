package com.mas6y6.mekanismadminoverride;

import java.util.ArrayList;
import java.util.UUID;

public class AdminOverride {
    private static final ArrayList<UUID> playerOverrides = new ArrayList<>();

    public static boolean isPlayerAdmin(UUID player) {
        return playerOverrides.contains(player);
    }

    public static boolean removeAdmin(UUID player) {
        return playerOverrides.remove(player);
    }

    public static boolean addAdmin(UUID player) {
        return playerOverrides.add(player);
    }
}
