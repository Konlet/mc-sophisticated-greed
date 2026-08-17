package dev.mikemoe.sophisticatedgreed.mixin;

import dev.mikemoe.sophisticatedgreed.BackpackHelper;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.wrapper.BackpackInventoryHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BackpackInventoryHandler.class, remap = false)
public abstract class BackpackInventoryHandlerMixin {
    @Inject(method = "isAllowed", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$blockNestedBackpacks(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (BackpackHelper.isBackpack(stack)) {
            cir.setReturnValue(false);
        }
    }
}
