package net.mods.doomblock.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.mods.doomblock.DoomBlockMod;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.mods.doomblock.block.entity.TimeOfDayDoomBlockEntity;
import net.mods.doomblock.world.TimeOfDayEnum;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record TimeOfDaySettingsButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<TimeOfDaySettingsButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(DoomBlockMod.MODID, "time_of_day_settings_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, TimeOfDaySettingsButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, TimeOfDaySettingsButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new TimeOfDaySettingsButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<TimeOfDaySettingsButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final TimeOfDaySettingsButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
	    Level world = entity.level();
	    if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
	        return;
	    if (world.isClientSide())
	        return;
	
	    TimeOfDayEnum[] values = TimeOfDayEnum.values();
	    if (buttonID >= 0 && buttonID < values.length) {
	        BlockEntity blockEntity = world.getBlockEntity(new BlockPos(x, y, z));
	        if (blockEntity instanceof TimeOfDayDoomBlockEntity timeEntity) {
	            timeEntity.setTimeOfDay(values[buttonID]);
	        }
	    }
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DoomBlockMod.addNetworkMessage(TYPE, STREAM_CODEC, TimeOfDaySettingsButtonMessage::handleData);
	}
}