package net.mods.doomblock.network;

import net.minecraft.core.SectionPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.procedures.GiveButtonInMiniDoomChestProcedure;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record ChestDoomBlocksButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

    public static final Type<ChestDoomBlocksButtonMessage> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(DoomBlockMod.MODID, "chest_doom_blocks_buttons"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ChestDoomBlocksButtonMessage> STREAM_CODEC =
        StreamCodec.of(
            (buf, msg) -> {
                buf.writeInt(msg.buttonID);
                buf.writeInt(msg.x);
                buf.writeInt(msg.y);
                buf.writeInt(msg.z);
            },
            buf -> new ChestDoomBlocksButtonMessage(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt())
        );

    @Override
    public Type<ChestDoomBlocksButtonMessage> type() {
        return TYPE;
    }

    public static void handleData(final ChestDoomBlocksButtonMessage message, final IPayloadContext context) {
        if (context.flow() == PacketFlow.SERVERBOUND) {
            context.enqueueWork(() ->
                handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)
            ).exceptionally(e -> {
                context.connection().disconnect(Component.literal(e.getMessage()));
                return null;
            });
        }
    }

    private static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
        Level world = entity.level();
        if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
            return;

        if (buttonID == 0) {
            entity.closeContainer();
        } else if (buttonID == 1) {
            GiveButtonInMiniDoomChestProcedure.execute(world, x, y, z, entity);
        }
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        DoomBlockMod.addNetworkMessage(TYPE, STREAM_CODEC, ChestDoomBlocksButtonMessage::handleData);
    }
}
