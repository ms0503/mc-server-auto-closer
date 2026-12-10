package dev.ms0503.mcserverautocloser.neoforge;

import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.MCSACMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLDedicatedServerSetupEvent;

import static dev.ms0503.mcserverautocloser.MCSACMod.LOG;

@Mod(MCSACInfo.MOD_ID)
public class MCSACModNeoForge {
    public MCSACModNeoForge(IEventBus bus) {
        bus.addListener(this::onDedicatedServerSetup);
    }

    public void onDedicatedServerSetup(@SuppressWarnings("unused") FMLDedicatedServerSetupEvent event) {
        MCSACMod.init();
        LOG.info("{} initialized!", MCSACInfo.MOD_NAME);
    }
}
