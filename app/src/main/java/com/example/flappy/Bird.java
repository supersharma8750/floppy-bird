package com.example.flappy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;

public class Bird {
    private Bitmap bird;
    private int x, y;
    private int velocity = 0;
    private final int GRAVITY = 2;
    private final int FLAP_POWER = -30;

    public Bird(Context context) {
        bird = BitmapFactory.decodeResource(context.getResources(), R.drawable.bird);
        x = 200;
        y = 500;
    }

    public void update() {
        velocity += GRAVITY;
        y += velocity;
        if (y < 0) y = 0;
    }

    public void draw(Canvas canvas) {
        canvas.drawBitmap(bird, x, y, null);
    }

    public void flap() {
        velocity = FLAP_POWER;
    }

    public Rect getRect() {
        return new Rect(x, y, x + bird.getWidth(), y + bird.getHeight());
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
