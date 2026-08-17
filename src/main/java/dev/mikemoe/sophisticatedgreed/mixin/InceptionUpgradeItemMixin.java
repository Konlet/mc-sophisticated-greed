package dev.mikemoe.sophisticatedgreed.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.upgrades.inception.InceptionUpgradeItem;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeSlotChangeResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collections;

@Mixin(value = InceptionUpgradeItem.class, remap = false)
public abstract class InceptionUpgradeItemMixin {
    @Inject(method = "canAddUpgradeTo", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$disableInception(
            IStorageWrapper storageWrapper,
            ItemStack upgradeStack,
            boolean firstLevelStorage,
            boolean isClientSide,
            CallbackInfoReturnable<UpgradeSlotChangeResult> cir
    ) {
        cir.setReturnValue(UpgradeSlotChangeResult.fail(
                Component.translatable("message.sophisticated_greed.inception_disabled"),
                Collections.emptySet(),
                Collections.emptySet(),
                Collections.emptySet()
        ));
    }
}
