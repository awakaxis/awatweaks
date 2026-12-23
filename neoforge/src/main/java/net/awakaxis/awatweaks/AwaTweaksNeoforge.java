package net.awakaxis.awatweaks;


import net.awakaxis.awatweaks.command.RemoveDoorsCommand;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(Constants.ID)
public class AwaTweaksNeoforge {

    public AwaTweaksNeoforge(IEventBus eventBus) {
        AwaTweaks.init();
        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class, registerCommandsEvent -> RemoveDoorsCommand.register(registerCommandsEvent.getDispatcher()));
    }
}