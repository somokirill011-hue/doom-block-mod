package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class PumpkinDoomBlockEntity extends DoomBlockEntity {
    public PumpkinDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.PUMPKIN_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Pumpkin Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Pumpkin Doom");
    }
}
