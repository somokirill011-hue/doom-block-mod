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
        // В SingleQuadParticle конструктор принимает сразу спрайт.
        // Берём первый кадр для инициализации, дальше будем менять вручную.
        super(level, x, y, z, spriteSet.first());
        
        this.spriteSet = spriteSet;

        // --- РАЗМЕР (аналог setSize(0.1f, 0.1f) из старого кода) ---
        // В SingleQuadParticle размер задаётся через setSize, но визуально 
        // дополнительно влияет quadSize. Мы сделаем так, чтобы итоговый размер был как в оригинале.
        this.setSize(0.1F, 0.1F);

        // --- СКОРОСТЬ (аналог xd=0, yd=-0.1, zd=0) ---
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;

        // Если ты хочешь жёстко зафиксировать поведение как в старом коде (снег летит вниз сам по себе),
        // можно раскомментировать эти строки, но лучше задавать скорость при спавне частицы:
        // this.xd = 0;
        // this.yd = -0.1;
        // this.zd = 0;

        // --- ВРЕМЯ ЖИЗНИ (аналог 40 + random.nextInt(20)) ---
        this.lifetime = 40 + this.random.nextInt(20);
        this.age = 0;

        // --- ФИЗИКА И ГРАВИТАЦИЯ (аналог hasPhysics = false, gravity = 0f) ---
        // В старом коде было hasPhysics = false. В SingleQuadParticle это значит, 
        // что мы сами управляем движением или оно задано начальной скоростью.
        this.hasPhysics = false; 
        this.gravity = 0.0f;

        // --- КОРРЕКЦИЯ РАЗМЕРА (аналог quadSize *= 2.8f) ---
        // В SingleQuadParticle есть поле quadSize, которое напрямую влияет на рендер.
        // Это нужно, чтобы компенсировать разницу в масштабировании между старым и новым API.
        this.quadSize *= 2.8f;
    }

    @Override
    public void tick() {
        super.tick();

        this.age++;

        // --- АНИМАЦИЯ (аналог (age / 3) % 4) ---
        frameIndex = (this.age / 3) % 4;
        
        // Переключаем кадр вручную.
        this.sprite = this.spriteSet.get(frameIndex, 4);

        // Проверка на смерть (аналог !removed)
        if (this.age >= this.lifetime) {
            this.remove();
            return;
        }

        // Защита: если улетела слишком низко (можно оставить или убрать)
        if (this.y < -64) {
            this.remove();
        }
    }

    // --- СЛОЙ РЕНДЕРА (аналог ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT) ---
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
            // Здесь ты задаёшь начальную скорость. 
            // Если в старом коде yd был -0.1 жёстко, то передавай сюда -0.1.
            return new SnowOneBlockParticle(level, x, y, z, velocityX, velocityY, velocityZ, this.spriteSet);
        }
    }

    public static SnowOneBlockParticleProvider provider(SpriteSet spriteSet) {
        return new SnowOneBlockParticleProvider(spriteSet);
    }
}
