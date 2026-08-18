package dev.mikemoe.sophisticatedgreed;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class BackpackHelper {
    public static final ResourceLocation INCEPTION_UPGRADE_ID =
            ResourceLocation.fromNamespaceAndPath("sophisticatedbackpacks", "inception_upgrade");

    private BackpackHelper() {
    }

    public static boolean isBackpack(ItemStack stack) {
        return !stack.isEmpty() && isBackpack(stack.getItem());
    }

    public static boolean isBackpack(Item item) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
        if (!"sophisticatedbackpacks".equals(itemId.getNamespace())) {
            return false;
        }
        String path = itemId.getPath();
        return path.equals("backpack") || path.endsWith("_backpack");
    }

    public static boolean isInceptionUpgrade(ItemStack stack) {
        return !stack.isEmpty() && isInceptionUpgrade(stack.getItem());
    }

    public static boolean isInceptionUpgrade(Item item) {
        return isInceptionUpgrade(BuiltInRegistries.ITEM.getKey(item));
    }

    public static boolean isInceptionUpgrade(ResourceLocation itemId) {
        return INCEPTION_UPGRADE_ID.equals(itemId);
    }
}
