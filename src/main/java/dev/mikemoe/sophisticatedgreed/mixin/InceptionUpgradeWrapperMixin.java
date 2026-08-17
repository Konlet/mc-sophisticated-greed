package dev.mikemoe.sophisticatedgreed.mixin;

import net.neoforged.neoforge.energy.IEnergyStorage;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.upgrades.inception.InceptionUpgradeWrapper;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;
import net.p3pp3rf1y.sophisticatedcore.inventory.ITrackedContentsItemHandler;
import net.p3pp3rf1y.sophisticatedcore.upgrades.IUpgradeWrapperAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

@Mixin(value = InceptionUpgradeWrapper.class, remap = false)
public abstract class InceptionUpgradeWrapperMixin {
    @Inject(method = "wrapInventory", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$disableInventoryWrap(
            ITrackedContentsItemHandler inventory,
            CallbackInfoReturnable<ITrackedContentsItemHandler> cir
    ) {
        cir.setReturnValue(inventory);
    }

    @Inject(method = "wrapAccessor", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$disableAccessorWrap(
            IUpgradeWrapperAccessor upgradeWrapperAccessor,
            CallbackInfoReturnable<IUpgradeWrapperAccessor> cir
    ) {
        cir.setReturnValue(upgradeWrapperAccessor);
    }

    @Inject(method = "wrapHandler", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$disableFluidWrap(
            @Nullable IStorageFluidHandler fluidHandler,
            ItemStack backpack,
            CallbackInfoReturnable<IStorageFluidHandler> cir
    ) {
        cir.setReturnValue(fluidHandler);
    }

    @Inject(method = "wrapStorage", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$disableEnergyWrap(
            @Nullable IEnergyStorage energyStorage,
            CallbackInfoReturnable<IEnergyStorage> cir
    ) {
        cir.setReturnValue(energyStorage);
    }
}
