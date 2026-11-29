package net.mods.doomblock.client.particle;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.multiplayer.ClientLevel;

@EventBusSubscriber(Dist.CLIENT)
public class SnowOneBlockParticle extends TextureSheetParticle {

    public static SnowOneBlockParticleProvider provider(SpriteSet spriteSet) {
        return new SnowOneBlockParticleProvider(spriteSet);
    }

    public static class SnowOneBlockParticleProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public SnowOneBlockParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ) {
            return new SnowOneBlockParticle(level, x, y, z, velocityX, velocityY, velocityZ, this.spriteSet);
        }
    }

    private final SpriteSet spriteSet;

    protected SnowOneBlockParticle(ClientLevel level, double x, double y, double z,
                                   double vx, double vy, double vz, SpriteSet spriteSet) {
        super(level, x, y, z);
        this.spriteSet = spriteSet;
        this.setSize(0.1f, 0.1f);
        this.xd = 0;
        this.yd = -0.1;
        this.zd = 0;
        this.lifetime = 40 + level.random.nextInt(20);
        this.hasPhysics = false;
        this.gravity = 0f;
		this.quadSize *= 2.8f;
        this.setSpriteFromAge(spriteSet);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.removed) {
            int frame = (this.age / 3) % 4;
            this.setSprite(this.spriteSet.get(frame, 4));
        }
    }
}
