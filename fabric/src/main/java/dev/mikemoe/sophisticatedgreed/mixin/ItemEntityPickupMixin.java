package dev.mikemoe.sophisticatedgreed.mixin;

import dev.mikemoe.sophisticatedgreed.BackpackLimitHandler;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ItemEntityPickupMixin {
    @Inject(method = "playerTouch", at = @At("HEAD"), cancellable = true)
    private void sophisticatedGreed$blockBackpackPickup(Player player, CallbackInfo ci) {
        ItemEntity itemEntity = (ItemEntity) (Object) this;
        if (BackpackLimitHandler.shouldBlockPickup(player, itemEntity.getItem())) {
            BackpackLimitHandler.notifyLimit(player);
            ci.cancel();
        }
    }
}
