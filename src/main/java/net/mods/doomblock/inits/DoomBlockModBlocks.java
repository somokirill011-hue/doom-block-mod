/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mods.doomblock.inits;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.mods.doomblock.block.*;
import net.mods.doomblock.DoomBlockMod;

import net.minecraft.world.level.block.Block;
import java.util.function.Function;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class DoomBlockModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(DoomBlockMod.MODID);
	public static final DeferredBlock<Block> DOOM;
	public static final DeferredBlock<Block> RED_DOOM;
	public static final DeferredBlock<Block> ORANGE_DOOM;
	public static final DeferredBlock<Block> YELLOW_DOOM;
	public static final DeferredBlock<Block> LIME_DOOM;
	public static final DeferredBlock<Block> LIGHT_BLUE_DOOM;
	public static final DeferredBlock<Block> CYAN_DOOM;
	public static final DeferredBlock<Block> BLUE_DOOM;
	public static final DeferredBlock<Block> PURPLE_DOOM;
	public static final DeferredBlock<Block> MAGENTA_DOOM;
	public static final DeferredBlock<Block> PINK_DOOM;
	public static final DeferredBlock<Block> WHITE_DOOM;
	public static final DeferredBlock<Block> INVISIBLE_DOOM;
	public static final DeferredBlock<Block> DOOM_FLART;
	public static final DeferredBlock<Block> FIRE_DOOM;
	public static final DeferredBlock<Block> RAINING_DOOM;
	public static final DeferredBlock<Block> SNOWING_DOOM;
	public static final DeferredBlock<Block> COBWEB_DOOM;
	public static final DeferredBlock<Block> NIGHT_DOOM;
	public static final DeferredBlock<Block> PUMPKIN_DOOM;
	static {
		DOOM = register("doom", DoomBlock::new);
		RED_DOOM = register("red_doom", RedDoomBlock::new);
		ORANGE_DOOM = register("orange_doom", OrangeDoomBlock::new);
		YELLOW_DOOM = register("yellow_doom", YellowDoomBlock::new);
		LIME_DOOM = register("lime_doom", LimeDoomBlock::new);
		LIGHT_BLUE_DOOM = register("light_blue_doom", LightBlueDoomBlock::new);
		CYAN_DOOM = register("cyan_doom", CyanDoomBlock::new);
		BLUE_DOOM = register("blue_doom", BlueDoomBlock::new);
		PURPLE_DOOM = register("purple_doom", PurpleDoomBlock::new);
		MAGENTA_DOOM = register("magenta_doom", MagentaDoomBlock::new);
		PINK_DOOM = register("pink_doom", PinkDoomBlock::new);
		WHITE_DOOM = register("white_doom", WhiteDoomBlock::new);
		INVISIBLE_DOOM = register("invisible_doom", InvisibleDoomBlock::new);
		DOOM_FLART = register("doom_flart", DoomFlartBlock::new);
		FIRE_DOOM = register("fire_doom", FireDoomBlock::new);
		RAINING_DOOM = register("raining_doom", RainingDoomBlock::new);
		SNOWING_DOOM = register("snowing_doom", SnowingDoomBlock::new);
		COBWEB_DOOM = register("cobweb_doom", CobwebDoomBlock::new);
		NIGHT_DOOM = register("night_doom", NightDoomBlock::new);
		PUMPKIN_DOOM = register("pumpkin_doom", PumpkinDoomBlock::new);
	}

	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}