package net.mods.doomblock.command;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

import net.minecraft.commands.Commands;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.mods.doomblock.procedures.CommandDoomBlockLogic;
import net.neoforged.bus.api.SubscribeEvent;

@EventBusSubscriber
public class DoomBlockCommand {
    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("doomblock")
                .requires(Commands.hasPermission(Commands.LEVEL_MODERATORS))
                .then(
                    Commands.argument("kill", BoolArgumentType.bool())
                        .then(
                            Commands.argument("type", StringArgumentType.string())
                                .then(
                                    Commands.argument("radiusX", DoubleArgumentType.doubleArg(1, 32))
                                        .then(
                                            Commands.argument("radiusY", DoubleArgumentType.doubleArg(1, 32))
                                                .then(
                                                    Commands.argument("radiusZ", DoubleArgumentType.doubleArg(1, 32))
                                                        .executes(context -> {
                                                            boolean kill = context.getArgument("kill", Boolean.class);
                                                            String type = context.getArgument("type", String.class);
                                                            return CommandDoomBlockLogic.executeDoomBlock(context, type, kill);
                                                        })
                                                )
                                        )
                                )
                        )
                )
        );
    }
}
