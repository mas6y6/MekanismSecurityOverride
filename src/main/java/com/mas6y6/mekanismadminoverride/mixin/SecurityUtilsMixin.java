package com.mas6y6.mekanismadminoverride.mixin;

import mekanism.api.security.IOwnerObject;
import mekanism.api.security.ISecurityObject;
import mekanism.common.lib.security.SecurityUtils;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;

@Mixin(SecurityUtils.class)
public class SecurityUtilsMixin {
    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccess(Lnet/minecraft/world/entity/player/Player;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void canAccess(Player player, Supplier<@Nullable ISecurityObject> securityProvider, Supplier<@Nullable IOwnerObject> ownerProvider, CallbackInfoReturnable<Boolean> cir) {

    }

    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccess(Lnet/minecraft/world/entity/player/Player;Ljava/lang/Object;Ljava/util/function/Function;Ljava/util/function/Function;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public <PROVIDER> void canAccess(Player player, PROVIDER provider, Function<PROVIDER, @Nullable ISecurityObject> securityProvider, Function<PROVIDER, @Nullable IOwnerObject> ownerProvider, CallbackInfoReturnable<Boolean> cir) {

    }

    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccess(Ljava/util/UUID;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void canAccess(@Nullable UUID player, Supplier<@Nullable ISecurityObject> securityProvider, Supplier<@Nullable IOwnerObject> ownerProvider, boolean isClient, CallbackInfoReturnable<Boolean> cir) {


    }

    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccess(Ljava/util/UUID;Ljava/lang/Object;Ljava/util/function/Function;Ljava/util/function/Function;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public <PROVIDER> void canAccess(@Nullable UUID player, PROVIDER provider, Function<PROVIDER, @Nullable ISecurityObject> securityProvider, Function<PROVIDER, @Nullable IOwnerObject> ownerProvider, boolean isClient, CallbackInfoReturnable<Boolean> cir) {

    }

    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccessObject(Lnet/minecraft/world/entity/player/Player;Lmekanism/api/security/ISecurityObject;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void canAccessObject(Player player, ISecurityObject security, CallbackInfoReturnable<Boolean> cir) {

    }

    @Inject(
            method = "Lmekanism/common/lib/security/SecurityUtils;canAccessObject(Ljava/util/UUID;Lmekanism/api/security/ISecurityObject;Z)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    public void canAccessObject(UUID player, ISecurityObject security, boolean isClient, CallbackInfoReturnable<Boolean> cir) {

    }
}