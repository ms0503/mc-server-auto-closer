package dev.ms0503.mcserverautocloser.forge;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import dev.ms0503.mcserverautocloser.MCSACConfig;
import dev.ms0503.mcserverautocloser.MCSACCore;
import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.impl.CommandSender;
import dev.ms0503.mcserverautocloser.impl.ConfigFileProvider;
import dev.ms0503.mcserverautocloser.impl.PlayerCounter;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.Logger;

@Mod(modid = MCSACInfo.MOD_ID, useMetadata = true)
public class MCSACModForge {
    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Logger log = event.getModLog();
        MinecraftForge.EVENT_BUS.register(this);
        MCSACConfig.Companion.init(ConfigFileProvider.INSTANCE);
        MCSACCore.INSTANCE.init(Log4jSlf4jAdapter.INSTANCE.adapt(log));
        log.info("Loaded setting: Enable time: {} - {}", MCSACConfig.Companion.getConfig().getEnableTimeStart(), MCSACConfig.Companion.getConfig().getEnableTimeEnd());
        log.info("Loaded setting: Wait for joining player: {} ms", MCSACConfig.Companion.getConfig().getWaitTime());
        log.info("{} initialized!", MCSACInfo.MOD_NAME);
    }

    @EventHandler
    public void onServerStarted(@SuppressWarnings("unused") FMLServerStartedEvent event) {
        MCSACCore.INSTANCE.onServerStarted(CommandSender.INSTANCE);
    }

    @SubscribeEvent
    public void onPlayerJoined(@SuppressWarnings("unused") PlayerEvent.PlayerLoggedInEvent event) {
        MCSACCore.INSTANCE.onPlayerJoined();
    }

    @SubscribeEvent
    public void onPlayerLeft(@SuppressWarnings("unused") PlayerEvent.PlayerLoggedOutEvent event) {
        MCSACCore.INSTANCE.onPlayerLeft(CommandSender.INSTANCE, PlayerCounter.INSTANCE);
    }
}
