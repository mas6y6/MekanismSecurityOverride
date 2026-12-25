package com.mas6y6.mekanismadminoverride.network;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public record SyncOverridesFromServerPacket(CompoundTag overrides) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SyncOverridesFromServerPacket> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath("mekanismadminoverride", "sync_overrides_from_server")
            );

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncOverridesFromServerPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.COMPOUND_TAG,
                    SyncOverridesFromServerPacket::overrides,
                    SyncOverridesFromServerPacket::new
            );

    @Override public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
