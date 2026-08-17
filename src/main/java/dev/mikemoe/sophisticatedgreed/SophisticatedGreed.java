package dev.mikemoe.sophisticatedgreed;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(SophisticatedGreed.MOD_ID)
public class SophisticatedGreed {
    public static final String MOD_ID = "sophisticated_greed";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SophisticatedGreed(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, GreedConfig.SPEC);
        NeoForge.EVENT_BUS.register(new BackpackLimitHandler());
        LOGGER.info("Sophisticated Greed loaded: one backpack per player, no Inception upgrade.");
    }
}
