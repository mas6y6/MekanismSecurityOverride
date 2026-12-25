package com.mas6y6.mekanismadminoverride;

import com.mas6y6.mekanismadminoverride.network.SyncOverridesFromServerPacket;
import net.minecraft.nbt.*;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Can exist on both sides
public class AdminOverride {
    private static final ArrayList<UUID> playerOverrides = new ArrayList<>();

    public static boolean isPlayerAdmin(UUID player) {
        return playerOverrides.contains(player);
    }

    public static void removeOverride(UUID player) {
        if (FMLEnvironment.dist.isClient()) {
            throw new IllegalStateException("removeAdmin should only be called on the server!");
        }

        syncOverridesToClients();

        playerOverrides.remove(player);
    }

    public static void addOverride(UUID player) {
        if (FMLEnvironment.dist.isClient()) {
            throw new IllegalStateException("addAdmin should only be called on the server!");
        }

        syncOverridesToClients();

        playerOverrides.add(player);
    }

    public static List<UUID> getOverrides() {
        return List.copyOf(playerOverrides);
    }

    public static synchronized void syncOverridesFromServer(SyncOverridesFromServerPacket packet) {
        if (!FMLEnvironment.dist.isClient()) {
            throw new IllegalStateException("SyncOverridesFromServer should only be called on the client!");
        }

        playerOverrides.clear();

        var list = packet.overrides().getList("overrides", Tag.TAG_INT_ARRAY);

        list.forEach(tag -> playerOverrides.add(NbtUtils.loadUUID(tag)));
    }

    public static synchronized void syncOverridesToClients() {
        if (FMLEnvironment.dist.isClient()) {
            throw new IllegalStateException("SyncOverridesFromServer should only be called on the server!");
        }

        var tag = new CompoundTag();
        var listTag = new ListTag();

        playerOverrides.forEach(uuid -> listTag.add(NbtUtils.createUUID(uuid)));

        tag.put("overrides", listTag);

        PacketDistributor.sendToAllPlayers(
                new SyncOverridesFromServerPacket(tag)
        );
    }
}
