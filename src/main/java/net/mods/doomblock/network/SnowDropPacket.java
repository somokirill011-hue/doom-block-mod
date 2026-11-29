package net.mods.doomblock.network;

import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.neoforged.api.distmarker.Dist;
import net.minecraft.client.multiplayer.ClientLevel;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;

import net.mods.doomblock.DoomBlockMod;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import net.mods.doomblock.init.DoomBlockModParticleTypes;

@EventBusSubscriber
public record SnowDropPacket(double x, double y, double z) implements CustomPacketPayload {

    public static final Type<SnowDropPacket> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(
            net.mods.doomblock.DoomBlockMod.MODID, "snow_drop"
        ));

    public static final StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, SnowDropPacket> STREAM_CODEC =
        StreamCodec.of(
            (buf, msg) -> {
                buf.writeDouble(msg.x);
                buf.writeDouble(msg.y);
                buf.writeDouble(msg.z);
            },
            buf -> new SnowDropPacket(
                buf.readDouble(),
                buf.readDouble(),
                buf.readDouble()
            )
        );

    @Override
    public Type<SnowDropPacket> type() {
        return TYPE;
    }

    public static void handleData(final SnowDropPacket message, final IPayloadContext context) {
        if (context.flow() == PacketFlow.CLIENTBOUND) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }

                ClientLevel level = Minecraft.getInstance().level;
                spawnSnowClient(level, message.x, message.y, message.z);
            });
        } else {
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void spawnSnowClient(ClientLevel level, double x, double y, double z) {
        int particleCount = 25;
        double spawnHeight = 5.0;

        for (int i = 0; i < particleCount; i++) {
            double offsetX = (Math.random() - 0.5) * 1.0;
            double offsetZ = (Math.random() - 0.5) * 1.0;

            level.addParticle(
                DoomBlockModParticleTypes.SNOW_ONE_BLOCK.get(),
                x + offsetX + 0.5,
                y + spawnHeight,
                z + offsetZ + 0.5,
                0, -0.8, 0
            );
        }
    }

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DoomBlockMod.addNetworkMessage(
		    SnowDropPacket.TYPE,
		    SnowDropPacket.STREAM_CODEC,
		    SnowDropPacket::handleData
		);
	}
}
