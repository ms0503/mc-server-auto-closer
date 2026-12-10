package dev.ms0503.mcserverautocloser.fabric;

import dev.ms0503.mcserverautocloser.MCSACInfo;
import dev.ms0503.mcserverautocloser.MCSACMod;
import net.fabricmc.api.DedicatedServerModInitializer;
import static dev.ms0503.mcserverautocloser.MCSACMod.LOG;

public class MCSACModFabric implements DedicatedServerModInitializer {
    @Override
    public void onInitializeServer() {
        MCSACMod.init();
        LOG.info("{} initialized!", MCSACInfo.MOD_NAME);
    }
}
