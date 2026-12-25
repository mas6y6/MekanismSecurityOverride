package com.mas6y6.mekanismadminoverride;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(
        value = Dist.DEDICATED_SERVER
)
public class ServerPlayEvents {
    @SubscribeEvent
    public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        if (AdminOverride.isPlayerAdmin(event.getEntity().getUUID())) {
            AdminOverride.removeOverride(event.getEntity().getUUID());
        }
    }
}
