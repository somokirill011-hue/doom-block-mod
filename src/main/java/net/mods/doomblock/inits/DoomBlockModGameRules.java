package net.mods.doomblock.inits;

import net.minecraft.world.level.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class DoomBlockModGameRules {
  public static GameRules.Key<GameRules.BooleanValue> DOOM_BLOCKS_WORK;
  
  @SubscribeEvent
  public static void registerGameRules(FMLCommonSetupEvent event) {
    DOOM_BLOCKS_WORK = GameRules.register("doomBlocksWork", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));
  }
}
