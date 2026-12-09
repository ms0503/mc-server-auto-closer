package dev.ms0503.mcserverautocloser.forge;

import dev.ms0503.mcserverautocloser.MCSACConfig;
import dev.ms0503.mcserverautocloser.MCSACCore;
import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.impl.CommandSender;
import dev.ms0503.mcserverautocloser.impl.ConfigFileProvider;
import dev.ms0503.mcserverautocloser.impl.PlayerCounter;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import org.apache.logging.log4j.Logger;

@EventBusSubscriber(modid = MCSACInfo.MOD_ID)
@Mod(modid = MCSACInfo.MOD_ID, useMetadata = true)
public class MCSACModForge {
    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Logger log = event.getModLog();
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
