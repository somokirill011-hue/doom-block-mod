package net.mods.doomblock.server;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.server.level.ServerLevel;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;

public class SnowLayersServer {
    private static final Map<BlockPos, Integer> tickAccumulator = new HashMap<>();
    public static final int TICKS_PER_LAYER = 1200;

    public static void processSnowFall(ServerLevel level, BlockPos pos, Entity entity) {
		if (entity == null)
			return;

        int ticks = tickAccumulator.getOrDefault(pos, 0);

        BlockPos abovePos = pos.above();
        BlockState aboveState = level.getBlockState(abovePos);
        int currentLayers = 0;

        if (aboveState.is(Blocks.SNOW)) {
            currentLayers = aboveState.getValue(SnowLayerBlock.LAYERS);
        }

        if (currentLayers >= 8) {
            return;
        }

        ticks += 1;

        if (ticks >= TICKS_PER_LAYER) {
            int newLayers = Math.min(currentLayers + 1, 8);

            BlockState newState = Blocks.SNOW.defaultBlockState().setValue(SnowLayerBlock.LAYERS, newLayers);
            level.setBlockAndUpdate(abovePos, newState);

            tickAccumulator.remove(pos);
        } else {
            tickAccumulator.put(pos, ticks);
        }

        entity.setTicksFrozen(300);
    }
}
