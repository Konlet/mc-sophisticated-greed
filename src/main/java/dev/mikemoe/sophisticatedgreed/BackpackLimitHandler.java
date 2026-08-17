package dev.mikemoe.sophisticatedgreed;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.p3pp3rf1y.sophisticatedbackpacks.util.PlayerInventoryProvider;

import java.util.ArrayList;
import java.util.List;

public class BackpackLimitHandler {
    private static final Component LIMIT_MESSAGE = Component
            .translatable("message.sophisticated_greed.backpack_limit")
            .withStyle(ChatFormatting.RED);

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onItemPickup(ItemEntityPickupEvent.Pre event) {
        Player player = event.getPlayer();
        if (player.level().isClientSide() || player.isSpectator()) {
            return;
        }

        ItemEntity itemEntity = event.getItemEntity();
        if (!BackpackHelper.isBackpack(itemEntity.getItem())) {
            return;
        }

        if (countBackpacks(player) >= GreedConfig.maxBackpacks()) {
            event.setCanPickup(TriState.FALSE);
            notifyLimit(player);
        }
    }

    @SubscribeEvent
    public void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.isSpectator()) {
            return;
        }

        if (BackpackHelper.isBackpack(event.getCrafting())) {
            dropExtraBackpacks(player);
        }
    }

    @SubscribeEvent
    public void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.isSpectator() || player.tickCount % 10 != 0) {
            return;
        }

        dropExtraBackpacks(player);
    }

    public static int countBackpacks(Player player) {
        int[] count = {0};
        PlayerInventoryProvider.get().runOnBackpacks(player, (backpack, handlerName, identifier, slot) -> {
            count[0]++;
            return false;
        });
        return count[0];
    }

    private static void dropExtraBackpacks(Player player) {
        int maxBackpacks = GreedConfig.maxBackpacks();
        List<ItemStack> extras = new ArrayList<>();
        int[] kept = {0};

        PlayerInventoryProvider.get().runOnBackpacks(player, (backpack, handlerName, identifier, slot) -> {
            if (kept[0] < maxBackpacks) {
                kept[0]++;
                return false;
            }

            extras.add(backpack.copy());
            backpack.setCount(0);
            return false;
        });

        if (extras.isEmpty()) {
            return;
        }

        player.getInventory().setChanged();
        for (ItemStack extra : extras) {
            if (!extra.isEmpty()) {
                player.drop(extra, false);
            }
        }

        notifyLimit(player);
    }

    private static void notifyLimit(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.displayClientMessage(LIMIT_MESSAGE, true);
        }
    }
}
