package com.altlauncher.afk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

public class ParticleBackgroundView extends View {

    private static final int PARTICLE_COUNT = 36;
    private final Particle[] particles = new Particle[PARTICLE_COUNT];
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Random random = new Random();
    private boolean initialized = false;

    private static class Particle {
        float x, y, radius, speedY, driftX;
        int alpha;
    }

    public ParticleBackgroundView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setClickable(false);
        setFocusable(false);
    }

    private void initParticles(int width, int height) {
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            Particle p = new Particle();
            p.x = random.nextFloat() * width;
            p.y = random.nextFloat() * height;
            p.radius = 2f + random.nextFloat() * 5f;
            p.speedY = 0.6f + random.nextFloat() * 1.6f;
            p.driftX = -0.35f + random.nextFloat() * 0.7f;
            p.alpha = 55 + random.nextInt(140);
            particles[i] = p;
        }
        initialized = true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w == 0 || h == 0) return;

        if (!initialized) {
            initParticles(w, h);
        }

        // Base dark blue gradient background
        canvas.drawColor(Color.parseColor("#020B24"));

        for (Particle p : particles) {
            p.y += p.speedY;
            p.x += p.driftX;

            if (p.y > h + 20f) {
                p.y = -20f;
                p.x = random.nextFloat() * w;
            }
            if (p.x < -20f) p.x = w + 20f;
            if (p.x > w + 20f) p.x = -20f;

            // Soft outer glow
            paint.setColor(Color.argb(p.alpha / 3, 0, 198, 255));
            canvas.drawCircle(p.x, p.y, p.radius * 2.2f, paint);

            // Bright core particle
            paint.setColor(Color.argb(p.alpha, 180, 235, 255));
            canvas.drawCircle(p.x, p.y, p.radius, paint);
        }

        // Loop smoothly at ~30-60fps without blocking UI
        postInvalidateOnAnimation();
    }
}
