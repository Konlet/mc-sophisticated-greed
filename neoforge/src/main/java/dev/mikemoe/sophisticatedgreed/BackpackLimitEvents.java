package dev.mikemoe.sophisticatedgreed;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class BackpackLimitEvents {
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onItemPickup(ItemEntityPickupEvent.Pre event) {
        Player player = event.getPlayer();
        if (BackpackLimitHandler.shouldBlockPickup(player, event.getItemEntity().getItem())) {
            event.setCanPickup(TriState.FALSE);
            BackpackLimitHandler.notifyLimit(player);
        }
    }

    @SubscribeEvent
    public void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        Player player = event.getEntity();
        if (BackpackLimitHandler.isEligible(player) && BackpackHelper.isBackpack(event.getCrafting())) {
            BackpackLimitHandler.dropExtraBackpacks(player);
        }
    }

    @SubscribeEvent
    public void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (BackpackLimitHandler.isEligible(player) && player.tickCount % 10 == 0) {
            BackpackLimitHandler.dropExtraBackpacks(player);
        }
    }
}
