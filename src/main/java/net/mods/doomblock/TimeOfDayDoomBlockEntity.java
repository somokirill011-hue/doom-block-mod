package net.mods.doomblock.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.HolderLookup;

import net.mods.doomblock.inits.DoomBlockModBlockEntities;
import net.mods.doomblock.world.TimeOfDayEnum;
import net.mods.doomblock.world.inventory.TimeOfDaySettingsMenu;
import net.minecraft.world.entity.player.Inventory;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class TimeOfDayDoomBlockEntity extends DoomBlockEntity {
    private int timeOfDayTick = -1;

    public TimeOfDayDoomBlockEntity(BlockPos position, BlockState state) {
        super(DoomBlockModBlockEntities.TIME_OF_DAY_DOOM.get(), position, state, 9);
    }

    public void setTimeOfDay(TimeOfDayEnum timeOfDay) {
        this.timeOfDayTick = timeOfDay.getTickValue();
        setChanged();
    }

    public TimeOfDayEnum getTimeOfDay() {
        return TimeOfDayEnum.fromTickValue(this.timeOfDayTick);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("TimeOfDay Doom");
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("TimeOfDay Doom");
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("doom_block:time_of_dayValue", this.timeOfDayTick);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.timeOfDayTick = tag.getInt("doom_block:time_of_dayValue");
    }

	@Override
	public AbstractContainerMenu createMenu(int id, Inventory inventory) {
		return new TimeOfDaySettingsMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(this.worldPosition));
	}
}
