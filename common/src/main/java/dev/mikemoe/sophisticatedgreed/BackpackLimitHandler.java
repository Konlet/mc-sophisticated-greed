package dev.mikemoe.sophisticatedgreed;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.util.PlayerInventoryProvider;

import java.util.ArrayList;
import java.util.List;

public final class BackpackLimitHandler {
    private static final Component LIMIT_MESSAGE = Component
            .translatable("message.sophisticated_greed.backpack_limit")
            .withStyle(ChatFormatting.RED);

    private BackpackLimitHandler() {
    }

    public static boolean shouldBlockPickup(Player player, ItemStack stack) {
        return isEligible(player) && BackpackHelper.isBackpack(stack) && countBackpacks(player) >= GreedConfig.maxBackpacks();
    }

    public static void dropExtraBackpacksIfNeeded(Player player) {
        if (isEligible(player)) {
            dropExtraBackpacks(player);
        }
    }

    public static boolean isEligible(Player player) {
        return !player.level().isClientSide() && !player.isSpectator();
    }

    public static int countBackpacks(Player player) {
        int[] count = {0};
        PlayerInventoryProvider.get().runOnBackpacks(player, (backpack, handlerName, identifier, slot) -> {
            count[0]++;
            return false;
        });
        return count[0];
    }

    public static void dropExtraBackpacks(Player player) {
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

    public static void notifyLimit(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.displayClientMessage(LIMIT_MESSAGE, true);
        }
    }
}
