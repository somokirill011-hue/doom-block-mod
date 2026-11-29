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

@EventBusSubscriber
public record RainDropPacket(double x, double y, double z) implements CustomPacketPayload {

    public static final Type<RainDropPacket> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(
            net.mods.doomblock.DoomBlockMod.MODID, "rain_drop"
        ));

    public static final StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, RainDropPacket> STREAM_CODEC =
        StreamCodec.of(
            (buf, msg) -> {
                buf.writeDouble(msg.x);
                buf.writeDouble(msg.y);
                buf.writeDouble(msg.z);
            },
            buf -> new RainDropPacket(
                buf.readDouble(),
                buf.readDouble(),
                buf.readDouble()
            )
        );

    @Override
    public Type<RainDropPacket> type() {
        return TYPE;
    }

    public static void handleData(final RainDropPacket message, final IPayloadContext context) {
        if (context.flow() == PacketFlow.CLIENTBOUND) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }

                ClientLevel level = Minecraft.getInstance().level;
                spawnRainClient(level, message.x, message.y, message.z);
            });
        } else {
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void spawnRainClient(ClientLevel level, double x, double y, double z) {

        int particleCount = 50;
        double spawnHeight = 7.0;

        for (int i = 0; i < particleCount; i++) {
            double offsetX = (Math.random() - 0.5) * 1.0;
            double offsetZ = (Math.random() - 0.5) * 1.0;

            level.addParticle(
                ParticleTypes.FALLING_WATER,
                x + offsetX + 0.5,
                y + spawnHeight,
                z + offsetZ + 0.5,
                0, -0.8, 0
            );
        }

        int splashCount = 30;
        for (int i = 0; i < splashCount; i++) {
            double offsetX = (Math.random() - 0.5) * 1.0;
            double offsetZ = (Math.random() - 0.5) * 1.0;

            level.addParticle(
                ParticleTypes.SPLASH,
                x + offsetX + 0.5,
                y + 0.2,
                z + offsetZ + 0.5,
                (Math.random() - 0.5) * 0.3,
                0.6,
                (Math.random() - 0.5) * 0.3
            );
        }

    }

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		DoomBlockMod.addNetworkMessage(
		    RainDropPacket.TYPE,
		    RainDropPacket.STREAM_CODEC,
		    RainDropPacket::handleData
		);
	}
}
