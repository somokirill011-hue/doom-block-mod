package net.mods.doomblock.inits;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DoomBlockModItems {
  public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems("doom_block");
 
  public static final DeferredItem<Item> DOOM_FLART_BUCKET = register("doom_flart_bucket", net.mods.doomblock.item.DoomFlartItem::new);
  
  public static final DeferredItem<Item> DOOM = block((DeferredHolder)DoomBlockModBlocks.DOOM);
  public static final DeferredItem<Item> RED_DOOM = block((DeferredHolder)DoomBlockModBlocks.RED_DOOM);
  public static final DeferredItem<Item> ORANGE_DOOM = block((DeferredHolder)DoomBlockModBlocks.ORANGE_DOOM);
  public static final DeferredItem<Item> YELLOW_DOOM = block((DeferredHolder)DoomBlockModBlocks.YELLOW_DOOM);
  public static final DeferredItem<Item> LIME_DOOM = block((DeferredHolder)DoomBlockModBlocks.LIME_DOOM);
  public static final DeferredItem<Item> LIGHT_BLUE_DOOM = block((DeferredHolder)DoomBlockModBlocks.LIGHT_BLUE_DOOM);
  public static final DeferredItem<Item> CYAN_DOOM = block((DeferredHolder)DoomBlockModBlocks.CYAN_DOOM);
  public static final DeferredItem<Item> BLUE_DOOM = block((DeferredHolder)DoomBlockModBlocks.BLUE_DOOM);
  public static final DeferredItem<Item> PURPLE_DOOM = block((DeferredHolder)DoomBlockModBlocks.PURPLE_DOOM);
  public static final DeferredItem<Item> MAGENTA_DOOM = block((DeferredHolder)DoomBlockModBlocks.MAGENTA_DOOM);
  public static final DeferredItem<Item> PINK_DOOM = block((DeferredHolder)DoomBlockModBlocks.PINK_DOOM);
  public static final DeferredItem<Item> WHITE_DOOM = block((DeferredHolder)DoomBlockModBlocks.WHITE_DOOM);
  public static final DeferredItem<Item> INVISIBLE_DOOM = block((DeferredHolder)DoomBlockModBlocks.INVISIBLE_DOOM);
  public static final DeferredItem<Item> FIRE_DOOM = block((DeferredHolder)DoomBlockModBlocks.FIRE_DOOM);
  public static final DeferredItem<Item> RAINING_DOOM = block((DeferredHolder)DoomBlockModBlocks.RAINING_DOOM);
  public static final DeferredItem<Item> SNOWING_DOOM = block((DeferredHolder)DoomBlockModBlocks.SNOWING_DOOM);
  public static final DeferredItem<Item> COBWEB_DOOM = block((DeferredHolder)DoomBlockModBlocks.COBWEB_DOOM);
  public static final DeferredItem<Item> NIGHT_DOOM = block((DeferredHolder)DoomBlockModBlocks.NIGHT_DOOM);
  public static final DeferredItem<Item> PUMPKIN_DOOM = block((DeferredHolder)DoomBlockModBlocks.PUMPKIN_DOOM);
  
  private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
    return REGISTRY.registerItem(name, supplier, new Item.Properties());
  }
  
  private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
    return block(block, new Item.Properties());
  }
  
  private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
    return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem((Block)block.get(), prop), properties);
  }
}
