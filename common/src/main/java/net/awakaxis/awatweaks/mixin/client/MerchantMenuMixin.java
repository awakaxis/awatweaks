package net.awakaxis.awatweaks.mixin.client;

import net.awakaxis.awatweaks.ClientSideMerchantExt;
import net.awakaxis.awatweaks.MerchantMenuExt;
import net.minecraft.world.entity.npc.ClientSideMerchant;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.trading.Merchant;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(MerchantMenu.class)
public abstract class MerchantMenuMixin implements MerchantMenuExt {
    @Shadow
    @Final
    private Merchant trader;

    @Override
    public void awatweaks$setInfinite() {
        if (trader instanceof ClientSideMerchant clientSideMerchant) {
            ((ClientSideMerchantExt)clientSideMerchant).awatweaks$setInfinite();
        }
    }
}
