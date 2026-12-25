package com.mas6y6.mekanismadminoverride;

import com.mas6y6.mekanismadminoverride.network.SyncOverridesFromServerPacket;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.registration.NetworkRegistry;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.neoforge.server.permission.PermissionAPI;

import java.util.List;
import java.util.Objects;

import static com.mas6y6.mekanismadminoverride.MekanismAdminOverride.OVERRIDE_PERMISSION_NODE;

public class CommandsHandlers {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var commandRoot = dispatcher.register(

                Commands.literal("mekanismadminoverride")
                        .requires(source -> source.getPlayer() != null &&
                                PermissionAPI.getPermission(
                                        source.getPlayer(),
                                        OVERRIDE_PERMISSION_NODE
                                ))
                        .then(
                                Commands.literal("add")
                                        .executes(CommandsHandlers::addCommandExecute)
                                        .then(
                                                Commands.argument("player", EntityArgument.player())
                                                    .executes(CommandsHandlers::addCommandExecute)
                                        )
                        )
                        .then(
                                Commands.literal("remove")
                                        .executes(CommandsHandlers::removeCommandExecute)
                                        .then(
                                                Commands.argument("player", EntityArgument.player())
                                                        .executes(CommandsHandlers::removeCommandExecute)
                                        )
                        ).then(
                                Commands.literal("list")
                                        .executes(CommandsHandlers::listCommandExecute)
                        )


        );

        dispatcher.register(
                Commands.literal("mekoadmin").redirect(commandRoot)
        );
    }

    private static int listCommandExecute(CommandContext<CommandSourceStack> context) {
        if (context.getSource().isPlayer()) {
            ServerPlayer player = context.getSource().getPlayer();
            assert player != null;
            if (!NetworkRegistry.hasChannel(
                    player.connection,
                    SyncOverridesFromServerPacket.TYPE.id()
            )) {
                context.getSource().sendFailure(Component.literal("Please install \"Mekanism: Admin Security Override\" on this client to use this command."));

                return 0;
            }
        }

        MinecraftServer server = Objects.requireNonNull(ServerLifecycleHooks.getCurrentServer());

        List<String> usernames = AdminOverride.getOverrides().stream()
                .map(uuid -> server.getPlayerList().getPlayer(uuid))
                .filter(Objects::nonNull)
                .map(player -> player.getGameProfile().getName())
                .toList();

        context.getSource().sendSystemMessage(Component.translatable("command.mekanismadminoverride.list", String.join(", ", usernames)));

        return 1;
    }

    private static int addCommandExecute(CommandContext<CommandSourceStack> context)
            throws CommandSyntaxException {
        ServerPlayer player;

        try {
            player = EntityArgument.getPlayer(context, "player");
        } catch (IllegalArgumentException ignored) {
            if (!context.getSource().isPlayer()) {
                context.getSource().sendFailure(
                        Component.translatable("command.mekanismadminoverride.not_player")
                );
                return 0;
            }

            player = context.getSource().getPlayerOrException();
        }

        if (!NetworkRegistry.hasChannel(
                player.connection,
                SyncOverridesFromServerPacket.TYPE.id()
        )) {
            context.getSource().sendFailure(Component.literal("Please install \"Mekanism: Admin Security Override\" on this client to use this command."));

            return 0;
        }

        AdminOverride.addOverride(player.getUUID());

        context.getSource().sendSystemMessage(
                Component.translatable("command.mekanismadminoverride.add.success")
        );

        return 1;
    }

    private static int removeCommandExecute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player;

        try {
            player = EntityArgument.getPlayer(context, "player");
        } catch (IllegalArgumentException ignored) {
            if (!context.getSource().isPlayer()) {
                context.getSource().sendFailure(
                        Component.translatable("command.mekanismadminoverride.not_player")
                );
                return 0;
            }

            player = context.getSource().getPlayerOrException();
        }

        if (!NetworkRegistry.hasChannel(
                player.connection,
                SyncOverridesFromServerPacket.TYPE.id()
        )) {
            context.getSource().sendFailure(Component.literal("Please install \"Mekanism: Admin Security Override\" on this client to use this command."));

            return 0;
        }

        AdminOverride.addOverride(player.getUUID());

        context.getSource().sendSystemMessage(
                Component.translatable("command.mekanismadminoverride.add.success")
        );

        context.getSource().sendSystemMessage(Component.translatable("command.mekanismadminoverride.remove.success"));

        return 1;
    }
}
