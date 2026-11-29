package net.mods.doomblock.procedures;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;

import net.mods.doomblock.inits.DoomBlockModGameRules;
import net.mods.doomblock.inits.DoomBlocksList;

public class DoomBlockKillLogicCommandProcedure {
    public static int execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments, String type, boolean kill) {
        if (!(world instanceof ServerLevel _serverLevel))
            return 0;

        if (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(DoomBlockModGameRules.THE_BLOCK_KILLS_THE_ENTITY.get())))
            return 0;

        int radiusX = 3;
        int radiusY = 3;
        int radiusZ = 3;

        try {
            radiusX = Math.min((int) Math.floor(DoubleArgumentType.getDouble(arguments, "radiusX")), 32);
            radiusY = Math.min((int) Math.floor(DoubleArgumentType.getDouble(arguments, "radiusY")), 32);
            radiusZ = Math.min((int) Math.floor(DoubleArgumentType.getDouble(arguments, "radiusZ")), 32);
        } catch (Exception ignored) {
        }

        BlockPos centerPos = BlockPos.containing(arguments.getSource().getPosition());

        int changedCount = 0;

        for (int dx = -radiusX; dx <= radiusX; dx++) {
            for (int dy = -radiusY; dy <= radiusY; dy++) {
                for (int dz = -radiusZ; dz <= radiusZ; dz++) {
                    if (dx == 0 && dy == 0 && dz == 0) continue;

                    BlockPos pos = centerPos.offset(dx, dy, dz);
                    BlockState state = world.getBlockState(pos);
                    var block = state.getBlock();

                    if (DoomBlocksList.matchesDoomType(block, type)) {
                        Property<?> propGeneric = block.getStateDefinition().getProperty("kill");
                        if (propGeneric instanceof BooleanProperty prop) {
                            world.setBlock(pos, state.setValue(prop, kill), Block.UPDATE_ALL);
                            changedCount++;
                        }
                    }
                }
            }
        }

        return changedCount;
    }
}
