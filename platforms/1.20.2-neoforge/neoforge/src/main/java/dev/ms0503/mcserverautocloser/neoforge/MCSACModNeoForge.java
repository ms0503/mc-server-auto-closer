package dev.ms0503.mcserverautocloser.neoforge;

import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.MCSACMod;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

import static dev.ms0503.mcserverautocloser.MCSACMod.LOG;

@Mod(MCSACInfo.MOD_ID)
public class MCSACModNeoForge {
    public MCSACModNeoForge() {
        NeoForge.EVENT_BUS.addListener(this::onDedicatedServerSetup);
    }

    public void onDedicatedServerSetup(@SuppressWarnings("unused") FMLDedicatedServerSetupEvent event) {
        MCSACMod.init();
        LOG.info("{} initialized!", MCSACInfo.MOD_NAME);
    }
}
