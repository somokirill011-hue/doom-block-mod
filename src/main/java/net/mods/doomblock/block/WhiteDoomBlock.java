package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import net.mods.doomblock.block.entity.WhiteDoomBlockEntity;
import net.mods.doomblock.procedures.DoomEntityCollidesInTheBlockProcedure;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.entity.InsideBlockEffectApplier;

public class WhiteDoomBlock extends BaseDoomBlock {
    public WhiteDoomBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
    @Override
    protected void onEntityInside(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier i, boolean isPrecise) {
        DoomEntityCollidesInTheBlockProcedure.executeWhite(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    protected void onStepOn(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockProcedure.executeWhite(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WhiteDoomBlockEntity(pos, state);
    }
}
