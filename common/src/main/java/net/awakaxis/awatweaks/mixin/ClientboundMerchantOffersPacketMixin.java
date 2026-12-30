package net.awakaxis.awatweaks.mixin;

import net.awakaxis.awatweaks.ClientboundMerchantOffersPacketExt;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientboundMerchantOffersPacket.class)
public abstract class ClientboundMerchantOffersPacketMixin implements ClientboundMerchantOffersPacketExt {
    @Unique boolean awatweaks$isInfinite = false;

    @Override
    public boolean awatweaks$isInfinite() {
        return awatweaks$isInfinite;
    }

    @Override
    public void awatweaks$markInfinite() {
        awatweaks$isInfinite = true;
    }

    @Inject(method = "write", at = @At("TAIL"))
    private void awatweaks$write(RegistryFriendlyByteBuf buffer, CallbackInfo ci) {
        buffer.writeBoolean(awatweaks$isInfinite);
    }

    @Inject(method = "<init>(Lnet/minecraft/network/RegistryFriendlyByteBuf;)V", at = @At("TAIL"))
    private void awatweaks$init(RegistryFriendlyByteBuf buffer, CallbackInfo ci) {
        awatweaks$isInfinite = buffer.readBoolean();
    }
}
