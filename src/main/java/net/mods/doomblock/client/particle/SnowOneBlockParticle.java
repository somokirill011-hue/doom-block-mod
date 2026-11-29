package net.mods.doomblock.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(Dist.CLIENT)
public class SnowOneBlockParticle extends SingleQuadParticle {

    private final SpriteSet spriteSet;
    private int frameIndex;

    protected SnowOneBlockParticle(ClientLevel level, double x, double y, double z,
                                   double vx, double vy, double vz, SpriteSet spriteSet) {
        super(level, x, y, z, spriteSet.first());
        this.spriteSet = spriteSet;
        this.setSize(0.1F, 0.1F);
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;
        this.lifetime = 40 + this.random.nextInt(20);
        this.age = 0;
        this.hasPhysics = false; 
        this.gravity = 0.0f;
        this.quadSize *= 2.8f;
    }

    @Override
    public void tick() {
        super.tick();
        this.age++;
        frameIndex = (this.age / 3) % 4;
        this.sprite = this.spriteSet.get(frameIndex, 4);
        if (this.age >= this.lifetime) {
            this.remove();
            return;
        }

        if (this.y < -64) {
            this.remove();
        }
    }

    @Override
    public SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.TRANSLUCENT;
    }

    public static class SnowOneBlockParticleProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public SnowOneBlockParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ,
                                       RandomSource random) {
            return new SnowOneBlockParticle(level, x, y, z, velocityX, velocityY - 0.1, velocityZ, this.spriteSet);
        }
    }

    public static SnowOneBlockParticleProvider provider(SpriteSet spriteSet) {
        return new SnowOneBlockParticleProvider(spriteSet);
    }
}
