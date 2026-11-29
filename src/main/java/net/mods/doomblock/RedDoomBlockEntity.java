package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class RedDoomBlockEntity extends DoomBlockEntity {
    public RedDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.RED_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Red Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Red Doom");
    }
}
