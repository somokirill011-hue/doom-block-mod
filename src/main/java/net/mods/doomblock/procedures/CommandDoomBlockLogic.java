package net.mods.doomblock.procedures;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;

import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlocksList;
import net.minecraft.server.level.ServerLevel;

public class CommandDoomBlockLogic {
    public static int executeKillLogic(LevelAccessor world, CommandContext<CommandSourceStack> context, String type, boolean kill, int radiusX, int radiusY, int radiusZ) {
        if (world instanceof ServerLevel _serverLevelGR0 && !_serverLevelGR0.getGameRules().getBoolean(DoomBlockModGameRules.DOOM_BLOCKS_WORK)) {
            return 0;
        }

        BlockPos centerPos = BlockPos.containing(context.getSource().getPosition());
        int changedCount = 0;

        for (int dx = -radiusX; dx <= radiusX; dx++) {
            for (int dy = -radiusY; dy <= radiusY; dy++) {
                for (int dz = -radiusZ; dz <= radiusZ; dz++) {
                    if (dx == 0 && dy == 0 && dz == 0) continue;

                    BlockPos pos = centerPos.offset(dx, dy, dz);
                    BlockState state = world.getBlockState(pos);
                    Block block = state.getBlock();

                    if (DoomBlocksList.matchesDoomType(block, type)) {
                        Property<?> propGeneric = block.getStateDefinition().getProperty("kill");
                        if (propGeneric instanceof BooleanProperty prop) {
                            world.setBlock(pos, state.setValue(prop, kill), net.minecraft.world.level.block.Block.UPDATE_ALL);
                            changedCount++;
                        }
                    }
                }
            }
        }

        return changedCount;
    }

    public static int executeDoomBlock(CommandContext<CommandSourceStack> context, String type, boolean killMode) {
        LevelAccessor world = context.getSource().getUnsidedLevel();

        int radiusX = Math.min((int) Math.floor(context.getArgument("radiusX", Double.class)), 32);
        int radiusY = Math.min((int) Math.floor(context.getArgument("radiusY", Double.class)), 32);
        int radiusZ = Math.min((int) Math.floor(context.getArgument("radiusZ", Double.class)), 32);

        int activatedCount = executeKillLogic(world, context, type, killMode, radiusX, radiusY, radiusZ);

        String killStatus = killMode ? "true" : "false";

        Component message = Component.translatable(
                "command.send_message.0",
                activatedCount,
                killStatus,
                radiusX
        ).withStyle(style -> style.withColor(net.minecraft.ChatFormatting.GREEN));

        context.getSource().sendSuccess(() -> message, false);

        return 1;
    }
}
