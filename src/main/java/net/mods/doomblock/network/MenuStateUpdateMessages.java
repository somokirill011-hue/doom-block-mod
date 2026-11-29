package net.mods.doomblock.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.inits.DoomBlockModMenus;
import net.mods.doomblock.inits.DoomBlockModScreens;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record MenuStateUpdateMessages(int elementType, String name, Object elementState) implements CustomPacketPayload {

    public static final Type<MenuStateUpdateMessages> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(DoomBlockMod.MODID, "menustate_update")
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, MenuStateUpdateMessages> STREAM_CODEC =
            StreamCodec.of(MenuStateUpdateMessages::write, MenuStateUpdateMessages::read);

    public static void write(FriendlyByteBuf buffer, MenuStateUpdateMessages message) {
        buffer.writeInt(message.elementType);
        buffer.writeUtf(message.name);
        if (message.elementType == 0) {
            buffer.writeUtf((String) message.elementState);
        } else if (message.elementType == 1) {
            buffer.writeBoolean((boolean) message.elementState);
        } else if (message.elementType == 2) {
            buffer.writeDouble(((Number) message.elementState).doubleValue());
        }
    }

    public static MenuStateUpdateMessages read(FriendlyByteBuf buffer) {
        int elementType = buffer.readInt();
        String name = buffer.readUtf();
        Object elementState = null;
        if (elementType == 0) {
            elementState = buffer.readUtf();
        } else if (elementType == 1) {
            elementState = buffer.readBoolean();
        } else if (elementType == 2) {
            elementState = buffer.readDouble();
        }
        return new MenuStateUpdateMessages(elementType, name, elementState);
    }

    @Override
    public Type<MenuStateUpdateMessages> type() {
        return TYPE;
    }

    public static void handleMenuState(MenuStateUpdateMessages message, IPayloadContext context) {
        if (message.name.length() > 256) {
            return;
        }
        if (message.elementState instanceof String s && s.length() > 8192) {
            return;
        }

        context.enqueueWork(() -> {
            if (context.player().containerMenu instanceof DoomBlockModMenus.MenuAccessor menu) {
                menu.getMenuState().put(message.elementType + ":" + message.name, message.elementState);
                if (context.flow() == PacketFlow.CLIENTBOUND && Minecraft.getInstance().screen instanceof DoomBlockModScreens.ScreenAccessor accessor) {
                    accessor.updateMenuState(message.elementType, message.name, message.elementState);
                }
            }
        }).exceptionally(e -> {
            context.connection().disconnect(Component.literal(e.getMessage()));
            return null;
        });
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        DoomBlockMod.addNetworkMessage(TYPE, STREAM_CODEC, MenuStateUpdateMessages::handleMenuState);
    }
}
