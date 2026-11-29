package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;

public class CobwebDoomBlockEntity extends DoomBlockEntity {
    public CobwebDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.COBWEB_DOOM.get(), position, state, 9);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Cobweb Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("Cobweb Doom");
    }
}
