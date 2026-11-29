package net.mods.doomblock.procedures;

import net.mods.doomblock.inits.DoomBlocksList;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class RightClickOnDoomBlockWithItemPlanksProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }

        ItemStack mainHand = (entity instanceof LivingEntity _livEnt) ? _livEnt.getMainHandItem() : ItemStack.EMPTY;
        if (mainHand.isEmpty()) {
            return;
        }

        if (!mainHand.is(ItemTags.PLANKS)) {
            return;
        }

        BlockPos pos = BlockPos.containing(x, y, z);
        BlockState state = world.getBlockState(pos);

        if (!DoomBlocksList.isDoomBlock(state.getBlock())) {
            return;
        }

        BooleanProperty chestProp = null;
        for (var prop : state.getProperties()) {
            if (prop instanceof BooleanProperty boolProp && "chest".equals(boolProp.getName())) {
                chestProp = boolProp;
                break;
            }
        }

        if (chestProp != null) {
            world.setBlock(pos, state.setValue(chestProp, true), 3);
        }
    }
}
