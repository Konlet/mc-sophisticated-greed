package dev.mikemoe.sophisticatedgreed;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class BackpackLimitEvents {
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onItemPickup(EntityItemPickupEvent event) {
        Player player = event.getEntity();
        if (BackpackLimitHandler.shouldBlockPickup(player, event.getItem().getItem())) {
            event.setCanceled(true);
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
    public void onPlayerTick(TickEvent.PlayerTickEvent.Post event) {
        Player player = event.player;
        if (BackpackLimitHandler.isEligible(player) && player.tickCount % 10 == 0) {
            BackpackLimitHandler.dropExtraBackpacks(player);
        }
    }
}
