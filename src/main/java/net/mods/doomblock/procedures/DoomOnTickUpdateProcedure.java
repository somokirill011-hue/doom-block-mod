package net.mods.doomblock.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber
public class DoomOnTickUpdateProcedure {
  @SubscribeEvent
  public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
    execute((Event)event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
  }
  
  public static void execute(LevelAccessor world, double x, double y, double z) {
    execute(null, world, x, y, z);
  }
  
  private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
    if (world instanceof Level) {
      Level _level = (Level)world;
      _level.updateNeighborsAt(BlockPos.containing(x, y, z), _level.getBlockState(BlockPos.containing(x, y, z)).getBlock());
    } 
  }
}
