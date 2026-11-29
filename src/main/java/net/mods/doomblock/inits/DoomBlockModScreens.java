package net.mods.doomblock.inits;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DoomBlockModScreens {
  @SubscribeEvent
  public static void clientLoad(RegisterMenuScreensEvent event) {
    event.register((MenuType)DoomBlockModMenus.CHEST_DOOM_BLOCKS.get(), net.mods.doomblock.client.gui.ChestDoomBlocksScreen::new);
    event.register((MenuType)DoomBlockModMenus.TIME_OF_DAY_SETTINGS.get(), net.mods.doomblock.client.gui.TimeOfDaySettingsScreen::new);

  }
  
  public static interface ScreenAccessor {
    void updateMenuState(int param1Int, String param1String, Object param1Object);
  }
}
