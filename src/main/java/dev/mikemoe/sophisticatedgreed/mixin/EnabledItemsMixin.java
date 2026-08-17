package dev.mikemoe.sophisticatedgreed.mixin;

import dev.mikemoe.sophisticatedgreed.BackpackHelper;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.p3pp3rf1y.sophisticatedcore.Config$Common$EnabledItems", remap = false)
public abstract class EnabledItemsMixin {
    @Inject(
            method = "isItemEnabled(Lnet/minecraft/resources/ResourceLocation;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void sophisticatedGreed$disableInceptionItem(ResourceLocation itemRegistryName, CallbackInfoReturnable<Boolean> cir) {
        if (BackpackHelper.isInceptionUpgrade(itemRegistryName)) {
            cir.setReturnValue(false);
        }
    }
}
