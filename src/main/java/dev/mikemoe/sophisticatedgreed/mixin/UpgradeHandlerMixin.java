package dev.mikemoe.sophisticatedgreed.mixin;

import dev.mikemoe.sophisticatedgreed.BackpackHelper;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = UpgradeHandler.class, remap = false)
public abstract class UpgradeHandlerMixin {
    @Inject(method = "isItemValid", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$rejectInceptionUpgrade(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (BackpackHelper.isInceptionUpgrade(stack)) {
            cir.setReturnValue(false);
        }
    }
}
