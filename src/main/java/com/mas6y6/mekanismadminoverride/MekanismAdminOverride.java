package com.mas6y6.mekanismadminoverride;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(MekanismAdminOverride.MODID)
public class MekanismAdminOverride {
    public static final String MODID = "mekanismadminoverride";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MekanismAdminOverride(IEventBus modEventBus, ModContainer modContainer) {
    }
}
