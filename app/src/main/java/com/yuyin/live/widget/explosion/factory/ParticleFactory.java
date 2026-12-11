package com.yuyin.live.widget.explosion.factory;

import android.graphics.Bitmap;
import android.graphics.Rect;

import com.yuyin.live.widget.explosion.particle.Particle;

/**
 */
public abstract class ParticleFactory {
    public abstract Particle[][] generateParticles(Bitmap bitmap, Rect bound);
}
