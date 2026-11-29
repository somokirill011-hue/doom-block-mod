package net.mods.doomblock.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.inits.DoomBlockModBlocks;

public class LavaNeighborProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos origin = BlockPos.containing(x, y, z);

        int closestLavaDistance = -1;

        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (dx == 0 && dz == 0) continue;

                if (world.getBlockState(origin.offset(dx, 0, dz)).getBlock() == Blocks.LAVA) {
                    int dist = Math.max(Math.abs(dx), Math.abs(dz));
                    if (closestLavaDistance == -1 || dist < closestLavaDistance) {
                        closestLavaDistance = dist;
                    }
                }
            }
        }

        if (closestLavaDistance == -1) {
            DoomBlockMod.queueServerWork(600, () -> {
                world.setBlock(origin, DoomBlockModBlocks.DOOM.get().defaultBlockState(), 3);
            });
        } else {
            int delay = closestLavaDistance == 1 ? 100
                     : closestLavaDistance == 2 ? 300
                     : 600;

            DoomBlockMod.queueServerWork(delay, () -> {
                world.setBlock(origin, DoomBlockModBlocks.DOOM_FLART.get().defaultBlockState(), 3);
            });
        }
    }
}
