package dev.mikemoe.sophisticatedgreed;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

@Mod(SophisticatedGreed.MOD_ID)
public class SophisticatedGreedNeoForge {
    public SophisticatedGreedNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        GreedConfig.bind(NeoForgeGreedConfig::maxBackpacks);
        modContainer.registerConfig(ModConfig.Type.SERVER, NeoForgeGreedConfig.SPEC);
        NeoForge.EVENT_BUS.register(new BackpackLimitEvents());
        SophisticatedGreed.LOGGER.info("Sophisticated Greed loaded on NeoForge: one backpack per player, no Inception upgrade.");
    }
}
