package net.mods.doomblock.procedures;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.ChatFormatting;

import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.mods.doomblock.procedures.DoomBlockKillLogicCommandProcedure;

public class SendMessageCommandProcedure {

    public static int executeDoomBlock(CommandContext<CommandSourceStack> context, String type, boolean killMode) {
        Level world = context.getSource().getUnsidedLevel();

        Entity entity = context.getSource().getEntity();
        if (entity == null && world instanceof ServerLevel serverLevel) {
            entity = FakePlayerFactory.getMinecraft(serverLevel);
        }

        Direction direction = (entity != null) ? entity.getDirection() : Direction.DOWN;

        int activatedCount = DoomBlockKillLogicCommandProcedure.execute(world, context, type, killMode);

        double radiusX = context.getArgument("radiusX", Double.class);
        String killStatus = killMode ? "true" : "false";

        Component message = Component.translatable(
                "command.send_message.0",
                activatedCount,
                killStatus,
                (int) radiusX
        ).withStyle(style -> style.withColor(ChatFormatting.GREEN));

        context.getSource().sendSuccess(() -> message, false);

        return 1;
    }
}
