package net.awakaxis.awatweaks.mixin;

import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ServerCommonPacketListenerImpl.class)
public abstract class ServerCommonPacketListenerImplMixin {
    @ModifyConstant(method = "keepConnectionAlive", constant = @Constant(longValue = 15000L))
    private long awatweaks$modifyKeepAliveTimeout(long constant) {
        return 120_000L;
    }

    @ModifyConstant(method = "checkIfClosed", constant = @Constant(longValue = 15000L))
    private long awatweaks$modifyCheckClosedTimeout(long constant) {
        return 120_000L;
    }
}
