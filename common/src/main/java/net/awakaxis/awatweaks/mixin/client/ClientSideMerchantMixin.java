package net.awakaxis.awatweaks.mixin.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.awakaxis.awatweaks.ClientSideMerchantExt;
import net.minecraft.world.entity.npc.ClientSideMerchant;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientSideMerchant.class)
public abstract class ClientSideMerchantMixin implements ClientSideMerchantExt {

    @Unique boolean awatweaks$isInfinite = false;

    @Override
    public void awatweaks$setInfinite() {
        awatweaks$isInfinite = true;
    }

    @WrapWithCondition(method = "notifyTrade", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/trading/MerchantOffer;increaseUses()V"))
    private boolean awatweaks$dontIncrease(MerchantOffer instance) {
        return !awatweaks$isInfinite;
    }
}
