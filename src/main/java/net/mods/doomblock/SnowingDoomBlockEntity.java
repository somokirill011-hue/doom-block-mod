package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class SnowingDoomBlockEntity extends DoomBlockEntity {
    public SnowingDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.SNOWING_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Snowing Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Snowing Doom");
    }
}
