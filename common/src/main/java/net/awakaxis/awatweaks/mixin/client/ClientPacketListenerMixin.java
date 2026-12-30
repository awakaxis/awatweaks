package net.awakaxis.awatweaks.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import net.awakaxis.awatweaks.ClientboundMerchantOffersPacketExt;
import net.awakaxis.awatweaks.MerchantMenuExt;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "handleMerchantOffers", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/MerchantMenu;setCanRestock(Z)V"))
    private void awatweaks$setIsInfinite(ClientboundMerchantOffersPacket packet, CallbackInfo ci, @Local MerchantMenu merchantMenu) {
        if (((ClientboundMerchantOffersPacketExt)packet).awatweaks$isInfinite()) ((MerchantMenuExt)merchantMenu).awatweaks$setInfinite();
    }
}
