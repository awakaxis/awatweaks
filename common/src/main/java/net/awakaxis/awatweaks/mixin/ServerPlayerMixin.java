package net.awakaxis.awatweaks.mixin;

import net.awakaxis.awatweaks.ClientboundMerchantOffersPacketExt;
import net.awakaxis.awatweaks.ServerPlayerExt;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin implements ServerPlayerExt {
    @Shadow
    public ServerGamePacketListenerImpl connection;

    @Override
    public void awatweaks$sendInfiniteOffers(int containerId, MerchantOffers offers, int level, int xp, boolean showProgress, boolean canRestock) {
        ClientboundMerchantOffersPacket packet = new ClientboundMerchantOffersPacket(containerId, offers, level, xp, showProgress, canRestock);
        ((ClientboundMerchantOffersPacketExt)packet).awatweaks$markInfinite();
        connection.send(packet);
    }
}
