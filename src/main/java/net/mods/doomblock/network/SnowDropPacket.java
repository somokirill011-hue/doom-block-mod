package net.mods.doomblock.network;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleType;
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
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.mods.doomblock.DoomBlockMod;
import net.mods.doomblock.inits.DoomBlockModParticleTypes;
import net.neoforged.api.distmarker.OnlyIn;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record SnowDropPacket(double x, double y, double z) implements CustomPacketPayload {

    public static final Type<SnowDropPacket> TYPE = new Type<>(
        ResourceLocation.fromNamespaceAndPath(DoomBlockMod.MODID, "snow_drop")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SnowDropPacket> STREAM_CODEC =
        StreamCodec.of(SnowDropPacket::write, SnowDropPacket::read);

    public static void write(FriendlyByteBuf buffer, SnowDropPacket message) {
        buffer.writeDouble(message.x);
        buffer.writeDouble(message.y);
        buffer.writeDouble(message.z);
    }

    public static SnowDropPacket read(FriendlyByteBuf buffer) {
        double x = buffer.readDouble();
        double y = buffer.readDouble();
        double z = buffer.readDouble();
        return new SnowDropPacket(x, y, z);
    }

    @Override
    public Type<SnowDropPacket> type() {
        return TYPE;
    }

    public static void handleData(SnowDropPacket message, IPayloadContext context) {
        // Защита от явно некорректных координат
        if (Math.abs(message.x) > 30_000_000 || Math.abs(message.y) > 256 || Math.abs(message.z) > 30_000_000) {
            return;
        }

        if (context.flow() == PacketFlow.CLIENTBOUND) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }

                ClientLevel level = Minecraft.getInstance().level;
                spawnSnowClient(level, message.x, message.y, message.z);
            }).exceptionally(e -> {
                context.connection().disconnect(Component.literal(e.getMessage()));
                return null;
            });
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
            TYPE,
            STREAM_CODEC,
            SnowDropPacket::handleData
        );
    }
}
