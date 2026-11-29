package net.mods.doomblock.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import net.mods.doomblock.block.entity.TimeOfDayDoomBlockEntity;
import net.mods.doomblock.procedures.DoomEntityCollidesInTheBlockProcedure;
import net.mods.doomblock.world.inventory.TimeOfDaySettingsMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.entity.InsideBlockEffectApplier;

public class TimeOfDayDoomBlock extends BaseDoomBlock {
    public TimeOfDayDoomBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void onEntityInside(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier i, boolean isPreside) {
        DoomEntityCollidesInTheBlockProcedure.executeTimeOfDay(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    protected void onStepOn(BlockState state, Level world, BlockPos pos, Entity entity) {
        DoomEntityCollidesInTheBlockProcedure.executeTimeOfDay(world, pos.getX(), pos.getY(), pos.getZ(), entity);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TimeOfDayDoomBlockEntity(pos, state);
    }

    @Override
    public int getLightDampening(BlockState state) {
        boolean isKillActive = getBoolProperty(state, this, "kill");

        if (isKillActive) {
        	return 0;
        } else {
        	return 15;
        }
    }

    private static boolean getBoolProperty(BlockState state, Block block, String name) {
        Property<?> prop = block.getStateDefinition().getProperty(name);
        if (prop instanceof BooleanProperty boolProp) {
            return state.getValue(boolProp);
        }
        return false;
    }

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		if (entity instanceof ServerPlayer player) {
			player.openMenu(new MenuProvider() {
				@Override
				public Component getDisplayName() {
					return Component.literal("G");
				}

				@Override
				public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
					return new TimeOfDaySettingsMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(pos));
				}
			}, pos);
		}
		return InteractionResult.SUCCESS;
	}
}
