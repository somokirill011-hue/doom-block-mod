package net.mods.doomblock.inits;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.mods.doomblock.inits.DoomBlockModBlocks;
import net.mods.doomblock.inits.DoomBlockModItems;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber
public class DoomBlockModTabs {
  public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "doom_block");
  
  @SubscribeEvent
  public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
    if (tabData.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.RED_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.ORANGE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.YELLOW_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.LIME_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.LIGHT_BLUE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.CYAN_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.BLUE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.PURPLE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.MAGENTA_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.PINK_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.WHITE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.INVISIBLE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.FIRE_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.RAINING_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.SNOWING_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.COBWEB_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.NIGHT_DOOM.get()).asItem());
      tabData.accept((ItemLike)((Block)DoomBlockModBlocks.PUMPKIN_DOOM.get()).asItem());
    } else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
      tabData.accept((ItemLike)DoomBlockModItems.DOOM_FLART_BUCKET.get());
    } 
  }
}
