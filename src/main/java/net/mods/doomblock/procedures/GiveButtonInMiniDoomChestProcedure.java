package net.mods.doomblock.procedures;

import net.mods.doomblock.inits.DoomBlockModMenus;
import net.mods.doomblock.inits.DoomBlockModItems;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;

public class GiveButtonInMiniDoomChestProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (!(entity instanceof Player player) || player.containerMenu == null) {
            return;
        }

        if (!(player.containerMenu instanceof DoomBlockModMenus.MenuAccessor menu)) {
            return;
        }

        var slots = menu.getSlots();

        boolean allRedstone = true;
        for (int i = 0; i < 4; i++) {
            if (!slots.get(i).getItem().is(Items.REDSTONE)) {
                allRedstone = false;
                break;
            }
        }
        if (!allRedstone) {
            return;
        }

        if (!slots.get(4).getItem().is(Blocks.DRIPSTONE_BLOCK.asItem())) {
            return;
        }

        if (Math.random() <= 0.95) {
            BlockPos pos = BlockPos.containing(x, y, z);
            BlockState bs = world.getBlockState(pos);
            if (bs.getBlock().getStateDefinition().getProperty("killing_with_a_touch") instanceof BooleanProperty prop) {
                world.setBlock(pos, bs.setValue(prop, true), 3);
            }
        } else {
            if (world instanceof ServerLevel serverLevel) {
                ItemEntity itemEntity = new ItemEntity(serverLevel, x, y, z, new ItemStack(DoomBlockModItems.DOOM_FLART_BUCKET.get()));
                itemEntity.setPickUpDelay(1);
                serverLevel.addFreshEntity(itemEntity);
            }
        }

        for (int i = 0; i < 4; i++) {
            slots.get(i).remove(1);
        }

        player.containerMenu.broadcastChanges();
    }
}
