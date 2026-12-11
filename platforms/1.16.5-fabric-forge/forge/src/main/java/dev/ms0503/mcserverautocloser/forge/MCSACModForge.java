package dev.ms0503.mcserverautocloser.forge;

import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.MCSACMod;
import me.shedaniel.architectury.platform.forge.EventBuses;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import static dev.ms0503.mcserverautocloser.MCSACMod.LOG;

@Mod(MCSACInfo.MOD_ID)
public class MCSACModForge {
    public MCSACModForge() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        EventBuses.registerModEventBus(MCSACInfo.MOD_ID, bus);
        bus.addListener(this::onDedicatedServerSetup);
    }

    public void onDedicatedServerSetup(@SuppressWarnings("unused") FMLDedicatedServerSetupEvent event) {
        MCSACMod.init();
        LOG.info("{} initialized!", MCSACInfo.MOD_NAME);
    }
}
