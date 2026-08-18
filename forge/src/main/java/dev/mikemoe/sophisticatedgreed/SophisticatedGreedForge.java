package dev.mikemoe.sophisticatedgreed;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SophisticatedGreed.MOD_ID)
public class SophisticatedGreedForge {
    public SophisticatedGreedForge(FMLJavaModLoadingContext context) {
        GreedConfig.bind(ForgeGreedConfig::maxBackpacks);
        context.registerConfig(ModConfig.Type.SERVER, ForgeGreedConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(new BackpackLimitEvents());
        SophisticatedGreed.LOGGER.info("Sophisticated Greed loaded on Forge: one backpack per player, no Inception upgrade.");
    }
}
