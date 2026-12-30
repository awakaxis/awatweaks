package net.awakaxis.awatweaks;

import net.minecraft.world.item.trading.MerchantOffers;

public interface ServerPlayerExt {
    void awatweaks$sendInfiniteOffers(int containerId, MerchantOffers offers, int level, int xp, boolean showProgress, boolean canRestock);
}
