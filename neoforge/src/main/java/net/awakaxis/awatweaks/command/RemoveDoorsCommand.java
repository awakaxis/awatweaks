package net.awakaxis.awatweaks.command;

import com.google.common.collect.ImmutableSet;
import com.mojang.brigadier.CommandDispatcher;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.util.List;

public class RemoveDoorsCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("cleanupdoors").requires(sourceStack -> sourceStack.hasPermission(2))
                        .executes(context -> {
                            CommandSourceStack source = context.getSource();
                            ServerSubLevelContainer container = ServerSubLevelContainer.getContainer(source.getLevel());
                            assert container != null;
                            int i = 0;
                            final List<ServerSubLevel> subLevels = List.copyOf(container.getAllSubLevels());
                            for (ServerSubLevel subLevel : subLevels) {
                                if (subLevel.getUserDataTag() != null && subLevel.getUserDataTag().getBoolean("awatweaksIsDoor")) {
                                    container.removeSubLevel(subLevel, SubLevelRemovalReason.REMOVED);
                                    i++;
                                }
                            }
                            if (i > 0) {
                                Component component = Component.literal(String.format("Removed %s door sublevels.", i));
                                source.sendSuccess(() -> component, true);
                            } else {
                                source.sendFailure(Component.literal("Found no doors to remove."));
                            }
                            return 0;
                        })
        );
    }
}
