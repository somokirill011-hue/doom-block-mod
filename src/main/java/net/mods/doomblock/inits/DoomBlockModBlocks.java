package net.mods.doomblock.inits;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.mods.doomblock.DoomBlockMod;

public class DoomBlockModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(DoomBlockMod.MODID);

  public static final DeferredBlock<Block> DOOM_FLART = register("doom_flart", net.mods.doomblock.block.DoomFlartBlock::new);
  
  public static final DeferredBlock<Block> DOOM = register("doom", net.mods.doomblock.block.DoomBlock::new);
  public static final DeferredBlock<Block> RED_DOOM = register("red_doom", net.mods.doomblock.block.RedDoomBlock::new);
  public static final DeferredBlock<Block> ORANGE_DOOM = register("orange_doom", net.mods.doomblock.block.OrangeDoomBlock::new);
  public static final DeferredBlock<Block> YELLOW_DOOM = register("yellow_doom", net.mods.doomblock.block.YellowDoomBlock::new);
  public static final DeferredBlock<Block> LIME_DOOM = register("lime_doom", net.mods.doomblock.block.LimeDoomBlock::new);
  public static final DeferredBlock<Block> LIGHT_BLUE_DOOM = register("light_blue_doom", net.mods.doomblock.block.LightBlueDoomBlock::new);
  public static final DeferredBlock<Block> CYAN_DOOM = register("cyan_doom", net.mods.doomblock.block.CyanDoomBlock::new);
  public static final DeferredBlock<Block> BLUE_DOOM = register("blue_doom", net.mods.doomblock.block.BlueDoomBlock::new);
  public static final DeferredBlock<Block> PURPLE_DOOM = register("purple_doom", net.mods.doomblock.block.PurpleDoomBlock::new);
  public static final DeferredBlock<Block> MAGENTA_DOOM = register("magenta_doom", net.mods.doomblock.block.MagentaDoomBlock::new);
  public static final DeferredBlock<Block> PINK_DOOM = register("pink_doom", net.mods.doomblock.block.PinkDoomBlock::new);
  public static final DeferredBlock<Block> WHITE_DOOM = register("white_doom", net.mods.doomblock.block.WhiteDoomBlock::new);
  public static final DeferredBlock<Block> INVISIBLE_DOOM = register("invisible_doom", net.mods.doomblock.block.InvisibleDoomBlock::new);
  public static final DeferredBlock<Block> FIRE_DOOM = register("fire_doom", net.mods.doomblock.block.FireDoomBlock::new);
  public static final DeferredBlock<Block> RAINING_DOOM = register("raining_doom", net.mods.doomblock.block.RainingDoomBlock::new);
  public static final DeferredBlock<Block> SNOWING_DOOM = register("snowing_doom", net.mods.doomblock.block.SnowingDoomBlock::new);
  public static final DeferredBlock<Block> COBWEB_DOOM = register("cobweb_doom", net.mods.doomblock.block.CobwebDoomBlock::new);
  public static final DeferredBlock<Block> NIGHT_DOOM = register("night_doom", net.mods.doomblock.block.NightDoomBlock::new);
  public static final DeferredBlock<Block> PUMPKIN_DOOM = register("pumpkin_doom", net.mods.doomblock.block.PumpkinDoomBlock::new);
 
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier, BlockBehaviour.Properties.of());
	}
}
