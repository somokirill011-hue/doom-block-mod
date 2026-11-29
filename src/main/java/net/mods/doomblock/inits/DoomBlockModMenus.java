package net.mods.doomblock.inits;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.mods.doomblock.network.MenuStateUpdateMessages;
import net.mods.doomblock.world.inventory.ChestDoomBlocksMenu;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.mods.doomblock.world.inventory.*;

public class DoomBlockModMenus {
  public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, "doom_block");
  
  public static final DeferredHolder<MenuType<?>, MenuType<ChestDoomBlocksMenu>> CHEST_DOOM_BLOCKS = REGISTRY.register("chest_doom_blocks", () -> IMenuTypeExtension.create(ChestDoomBlocksMenu::new));
  public static final DeferredHolder<MenuType<?>, MenuType<TimeOfDaySettingsMenu>> TIME_0F_DAY_SETTINGS = REGISTRY.register("time_of_day_settings", () -> IMenuTypeExtension.create(TimeOfDaySettingsMenu::new));
  
  public static interface MenuAccessor {
    Map<String, Object> getMenuState();
    
    Map<Integer, Slot> getSlots();
    
    default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
      getMenuState().put("" + elementType + ":" + elementType, elementState);
      if (player instanceof ServerPlayer) {
        ServerPlayer serverPlayer = (ServerPlayer)player;
        PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessages(elementType, name, elementState), new net.minecraft.network.protocol.common.custom.CustomPacketPayload[0]);
      } else if ((player.level()).isClientSide) {
        Screen screen = (Minecraft.getInstance()).screen;
        if (screen instanceof DoomBlockModScreens.ScreenAccessor) {
          DoomBlockModScreens.ScreenAccessor accessor = (DoomBlockModScreens.ScreenAccessor)screen;
          if (needClientUpdate)
            accessor.updateMenuState(elementType, name, elementState); 
        } 
        ClientPacketDistributor.sendToServer(new MenuStateUpdateMessages(elementType, name, elementState), new net.minecraft.network.protocol.common.custom.CustomPacketPayload[0]);
      } 
    }
    
    default <T> T getMenuState(int elementType, String name, T defaultValue) {
      try {
        return (T)getMenuState().getOrDefault("" + elementType + ":" + elementType, defaultValue);
      } catch (ClassCastException e) {
        return defaultValue;
      } 
    }
  }
}
