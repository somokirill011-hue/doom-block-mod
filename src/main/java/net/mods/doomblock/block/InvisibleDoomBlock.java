package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import net.mods.doomblock.block.entity.InvisibleDoomBlockEntity;
import net.mods.doomblock.procedures.DoomEntityCollidesInTheBlockOtherProcedure;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class InvisibleDoomBlock extends BaseDoomBlock {
    public InvisibleDoomBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
    @Override
    protected void onEntityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockOtherProcedure.Invisible.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    protected void onStepOn(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockOtherProcedure.Invisible.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new InvisibleDoomBlockEntity(pos, state);
    }
}
