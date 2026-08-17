package dev.mikemoe.sophisticatedgreed;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackItem;
import net.p3pp3rf1y.sophisticatedbackpacks.upgrades.inception.InceptionUpgradeItem;

public final class BackpackHelper {
    public static final ResourceLocation INCEPTION_UPGRADE_ID =
            ResourceLocation.fromNamespaceAndPath("sophisticatedbackpacks", "inception_upgrade");

    private BackpackHelper() {
    }

    public static boolean isBackpack(ItemStack stack) {
        return !stack.isEmpty() && isBackpack(stack.getItem());
    }

    public static boolean isBackpack(Item item) {
        return item instanceof BackpackItem;
    }

    public static boolean isInceptionUpgrade(ItemStack stack) {
        return !stack.isEmpty() && isInceptionUpgrade(stack.getItem());
    }

    public static boolean isInceptionUpgrade(Item item) {
        return item instanceof InceptionUpgradeItem;
    }

    public static boolean isInceptionUpgrade(ResourceLocation itemId) {
        return INCEPTION_UPGRADE_ID.equals(itemId);
    }
}
