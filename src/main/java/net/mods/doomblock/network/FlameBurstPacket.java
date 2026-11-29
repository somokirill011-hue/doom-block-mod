package net.mods.doomblock.network;

import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import net.mods.doomblock.DoomBlockMod;

@EventBusSubscriber
public record FlameBurstPacket(double x, double y, double z) implements CustomPacketPayload {

    public static final Type<FlameBurstPacket> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(
            net.mods.doomblock.DoomBlockMod.MODID, "flame_burst"
        ));

    public static final StreamCodec<RegistryFriendlyByteBuf, FlameBurstPacket> STREAM_CODEC =
        StreamCodec.of(
            (buf, msg) -> {
                buf.writeDouble(msg.x);
                buf.writeDouble(msg.y);
                buf.writeDouble(msg.z);
            },
            buf -> new FlameBurstPacket(
                buf.readDouble(),
                buf.readDouble(),
                buf.readDouble()
            )
        );

    @Override
    public Type<FlameBurstPacket> type() {
        return TYPE;
    }

    public static void handleData(final FlameBurstPacket message, final IPayloadContext context) {
        if (context.flow() == PacketFlow.CLIENTBOUND) {
            context.enqueueWork(() -> {
                if (Minecraft.getInstance().level == null) {
                    return;
                }

                ClientLevel level = Minecraft.getInstance().level;
                spawnFlamesClient(level, message.x, message.y, message.z);
            });
        }
    }

    private static void spawnFlamesClient(ClientLevel level, double x, double y, double z) {
        java.util.Random random = new java.util.Random();
        int particleCount = 12;

        for (int i = 0; i < particleCount; i++) {
            double spawnY = y + (random.nextDouble() * 1.2);
            double heightFromBase = spawnY - y;
            double spreadFactor = heightFromBase * 0.8;

            double offsetX = (random.nextDouble() * (1.0 + spreadFactor)) - (0.5 + (spreadFactor * 0.5));
            double offsetZ = (random.nextDouble() * (1.0 + spreadFactor)) - (0.5 + (spreadFactor * 0.5));

            double velocityY = 1.5 + (random.nextDouble() * 1.5);

            double velocityX = (random.nextDouble() * (0.2 + spreadFactor)) - (0.1 + (spreadFactor * 0.1));
            double velocityZ = (random.nextDouble() * (0.2 + spreadFactor)) - (0.1 + (spreadFactor * 0.1));

            level.addParticle(
                ParticleTypes.FLAME,
                x + offsetX,
                spawnY,
                z + offsetZ,
                velocityX,
                velocityY,
                velocityZ
            );
        }
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        DoomBlockMod.addNetworkMessage(
            FlameBurstPacket.TYPE,
            FlameBurstPacket.STREAM_CODEC,
            FlameBurstPacket::handleData
        );
    }
}
