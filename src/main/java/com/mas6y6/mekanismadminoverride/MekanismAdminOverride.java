package com.mas6y6.mekanismadminoverride;

import com.mas6y6.mekanismadminoverride.network.SyncOverridesFromServerPacket;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.server.permission.events.PermissionGatherEvent;
import net.neoforged.neoforge.server.permission.nodes.PermissionNode;
import net.neoforged.neoforge.server.permission.nodes.PermissionTypes;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(MekanismAdminOverride.MODID)
public class MekanismAdminOverride {
    public static final String MODID = "mekanismadminoverride";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final PermissionNode<Boolean> OVERRIDE_PERMISSION_NODE =
            new PermissionNode<>(
                    MODID,
                    "override",
                    PermissionTypes.BOOLEAN,
                    (player, playerUUID, contexts) ->
                            player != null && player.hasPermissions(2) // OP
            );

    private final ModContainer modContainer;

    public MekanismAdminOverride(IEventBus modEventBus, ModContainer modContainer) {
        this.modContainer = modContainer;

        modEventBus.addListener(this::networkRegistration);
        NeoForge.EVENT_BUS.addListener(this::commandsRegistration);
        NeoForge.EVENT_BUS.addListener(this::permissionRegistration);
    }

    public void networkRegistration(RegisterPayloadHandlersEvent event) {
        var registry = event.registrar(String.valueOf(modContainer.getModInfo().getVersion())).optional();

        registry.playToClient(
                SyncOverridesFromServerPacket.TYPE,
                SyncOverridesFromServerPacket.STREAM_CODEC,
                (packet,context) -> {
                    context.enqueueWork(() -> {
                        AdminOverride.syncOverridesFromServer(packet);
                    });
                }
        );
    }

    public void permissionRegistration(PermissionGatherEvent.Nodes event) {
        event.addNodes(OVERRIDE_PERMISSION_NODE);
    }

    public void commandsRegistration(RegisterCommandsEvent event) {
        CommandsHandlers.register(event.getDispatcher());
    }
}
