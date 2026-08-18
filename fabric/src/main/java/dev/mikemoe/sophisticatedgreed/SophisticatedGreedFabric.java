package dev.mikemoe.sophisticatedgreed;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class SophisticatedGreedFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FabricGreedConfig.load();
        GreedConfig.bind(FabricGreedConfig::maxBackpacks);

        ServerTickEvents.END_WORLD_TICK.register(level -> {
            for (ServerPlayer player : level.players()) {
                if (BackpackLimitHandler.isEligible(player) && player.tickCount % 10 == 0) {
                    BackpackLimitHandler.dropExtraBackpacks(player);
                }
            }
        });

        SophisticatedGreed.LOGGER.info("Sophisticated Greed loaded on Fabric: one backpack per player, no Inception upgrade.");
    }
}
