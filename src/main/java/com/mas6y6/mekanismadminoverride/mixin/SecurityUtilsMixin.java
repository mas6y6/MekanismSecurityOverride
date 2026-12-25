package com.mas6y6.mekanismadminoverride.mixin;

import com.mas6y6.mekanismadminoverride.AdminOverride;
import mekanism.api.security.IOwnerObject;
import mekanism.api.security.ISecurityObject;
import mekanism.common.lib.security.SecurityUtils;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;

@Mixin(SecurityUtils.class)
public class SecurityUtilsMixin {
    @Inject(
            method = "canAccess(Lnet/minecraft/world/entity/player/Player;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void securityOverride$canAccess(
            Player player,
            Supplier<@Nullable ISecurityObject> securityProvider,
            Supplier<@Nullable IOwnerObject> ownerProvider,
            CallbackInfoReturnable<Boolean> cir)
    {
        var uuid = Objects.requireNonNull(player).getUUID();

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "canAccess(Lnet/minecraft/world/entity/player/Player;Ljava/lang/Object;Ljava/util/function/Function;Ljava/util/function/Function;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public <PROVIDER> void securityOverride$canAccess(
            Player player,
            PROVIDER provider,
            Function<PROVIDER, @Nullable ISecurityObject> securityProvider,
            Function<PROVIDER, @Nullable IOwnerObject> ownerProvider,
            CallbackInfoReturnable<Boolean> cir) {
        var uuid = Objects.requireNonNull(player).getUUID();

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "canAccess(Ljava/util/UUID;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void securityOverride$canAccess(
            @Nullable UUID player,
            Supplier<@Nullable ISecurityObject> securityProvider,
            Supplier<@Nullable IOwnerObject> ownerProvider,
            boolean isClient,
            CallbackInfoReturnable<Boolean> cir) {
        var uuid = Objects.requireNonNull(player);

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "canAccess(Ljava/util/UUID;Ljava/lang/Object;Ljava/util/function/Function;Ljava/util/function/Function;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public <PROVIDER> void securityOverride$canAccess(
            @Nullable UUID player,
            PROVIDER provider,
            Function<PROVIDER, @Nullable ISecurityObject> securityProvider,
            Function<PROVIDER, @Nullable IOwnerObject> ownerProvider,
            boolean isClient,
            CallbackInfoReturnable<Boolean> cir) {
        var uuid = Objects.requireNonNull(player);

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "canAccessObject(Lnet/minecraft/world/entity/player/Player;Lmekanism/api/security/ISecurityObject;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void securityOverride$canAccessObject(
            Player player,
            ISecurityObject security,
            CallbackInfoReturnable<Boolean> cir) {
        var uuid = Objects.requireNonNull(player).getUUID();

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "canAccessObject(Ljava/util/UUID;Lmekanism/api/security/ISecurityObject;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void securityOverride$canAccessObject(
            UUID player,
            ISecurityObject security,
            boolean isClient,
            CallbackInfoReturnable<Boolean> cir) {
        var uuid = Objects.requireNonNull(player);

        if (AdminOverride.isPlayerAdmin(uuid)) {
            cir.setReturnValue(true);
        }
    }
}