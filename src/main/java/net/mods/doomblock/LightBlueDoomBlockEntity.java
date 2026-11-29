package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class LightBlueDoomBlockEntity extends DoomBlockEntity {
    public LightBlueDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.LIGHT_BLUE_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Light Blue Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Light Blue Doom");
    }
}
