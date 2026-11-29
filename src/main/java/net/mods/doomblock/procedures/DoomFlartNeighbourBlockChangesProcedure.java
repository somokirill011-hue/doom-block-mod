package net.mods.doomblock.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;

import net.mods.doomblock.DoomBlockMod;

public class DoomFlartNeighbourBlockChangesProcedure {
    private static final int[] DX = {0, 0, 1, -1, 0, 0};
    private static final int[] DY = {-1, 1, 0, 0, 0, 0};
    private static final int[] DZ = {0, 0, 0, 0, -1, 1};

    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos center = BlockPos.containing(x, y, z);

        for (int i = 0; i < 6; i++) {
            BlockPos pos = center.offset(DX[i], DY[i], DZ[i]);
            float speed = world.getBlockState(pos).getDestroySpeed(world, pos);

            if (speed == -1) continue;

            int delay = getDelayForSpeed(speed);
            if (delay >= 0) {
                scheduleBreak(world, pos, center, delay);
            }
        }
    }

    private static int getDelayForSpeed(float speed) {
        if (speed == 0) return 0;
        if (speed < 1.0F) return 100;
        if (speed < 3.0F) return 400;
        if (speed < 10.0F) return 1000;
        return 10000;
    }

    private static void scheduleBreak(LevelAccessor world, BlockPos target, BlockPos dropPos, int delay) {
        DoomBlockMod.queueServerWork(delay, () -> {
            Block.dropResources(world.getBlockState(target), world, dropPos, null);
            world.destroyBlock(target, false);
        });
    }
}
