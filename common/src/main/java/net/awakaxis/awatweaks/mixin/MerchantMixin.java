package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.awakaxis.awatweaks.ServerPlayerExt;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Merchant.class)
public interface MerchantMixin {
    @WrapOperation(method = "openTradingScreen", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;sendMerchantOffers(ILnet/minecraft/world/item/trading/MerchantOffers;IIZZ)V"))
    private void awatweaks$sendInfiniteOffers(Player instance, int containerId, MerchantOffers offers, int villagerLevel, int villagerXp, boolean showProgress, boolean canRestock, Operation<Void> original) {
        if (this instanceof Villager && instance instanceof ServerPlayer serverPlayer) {
            ((ServerPlayerExt) serverPlayer).awatweaks$sendInfiniteOffers(containerId, offers, villagerLevel, villagerXp, showProgress, canRestock);
        } else {
            original.call(instance, containerId, offers, villagerLevel, villagerXp, showProgress, canRestock);
        }
    }
}
