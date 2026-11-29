package net.mods.doomblock.inits;

import net.minecraft.world.level.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class DoomBlockModGameRules {
  public static GameRules.Key<GameRules.BooleanValue> THE_BLOCK_KILLS_THE_ENTITY;
  
  @SubscribeEvent
  public static void registerGameRules(FMLCommonSetupEvent event) {
    THE_BLOCK_KILLS_THE_ENTITY = GameRules.register("theBlockKillsTheEntity", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));
  }
}
