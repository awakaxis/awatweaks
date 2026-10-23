package net.awakaxis.awatweaks;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.ID)
public class AwaTweaksNeoforge {

    public AwaTweaksNeoforge(IEventBus eventBus) {
        AwaTweaks.init();
    }
}