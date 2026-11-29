package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class InvisibleDoomBlockEntity extends DoomBlockEntity {
    public InvisibleDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.INVISIBLE_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Invisible Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Invisible Doom");
    }
}
