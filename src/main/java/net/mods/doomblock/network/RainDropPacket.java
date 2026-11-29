package net.mods.doomblock.network;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.mods.doomblock.DoomBlockMod;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record RainDropPacket(double x, double y, double z) implements CustomPacketPayload {

    public static final Type<RainDropPacket> TYPE = new Type<>(
        ResourceLocation.fromNamespaceAndPath(DoomBlockMod.MODID, "rain_drop")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, RainDropPacket> STREAM_CODEC =
        StreamCodec.of(RainDropPacket::write, RainDropPacket::read);

    public static void write(FriendlyByteBuf buffer, RainDropPacket message) {
        buffer.writeDouble(message.x);
        buffer.writeDouble(message.y);
        buffer.writeDouble(message.z);
    }

    public static RainDropPacket read(FriendlyByteBuf buffer) {
        double x = buffer.readDouble();
        double y = buffer.readDouble();
        double z = buffer.readDouble();
        return new RainDropPacket(x, y, z);
    }

    @Override
    public Type<RainDropPacket> type() {
        return TYPE;
    }

    public static void handleData(RainDropPacket message, IPayloadContext context) {
        if (Math.abs(message.x) > 30_000_000 || Math.abs(message.y) > 256 || Math.abs(message.z) > 30_000_000) {
            return;
        }

        if (context.flow() == PacketFlow.CLIENTBOUND) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }

                ClientLevel level = Minecraft.getInstance().level;
                spawnRainClient(level, message.x, message.y, message.z);
            }).exceptionally(e -> {
                context.connection().disconnect(Component.literal(e.getMessage()));
                return null;
            });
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
            TYPE,
            STREAM_CODEC,
            RainDropPacket::handleData
        );
    }
}
