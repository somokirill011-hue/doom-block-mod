package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import net.mods.doomblock.block.entity.RainingDoomBlockEntity;
import net.mods.doomblock.procedures.DoomEntityCollidesInTheBlockProcedure;
import net.minecraft.world.level.block.state.BlockState;
import net.mods.doomblock.DoomBlockMod;
import net.minecraft.world.level.BlockGetter;

public class RainingDoomBlock extends BaseDoomBlock {
    @Override
    protected void onEntityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockProcedure.executeRain(world, pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    protected void onStepOn(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockProcedure.executeRain(world, pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new RainingDoomBlockEntity(pos, state);
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter blockGetter, BlockPos pos) {
    	return 0;
    }
}
