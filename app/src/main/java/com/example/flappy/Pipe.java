package com.example.flappy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;

public class Pipe {
    private Bitmap topPipe, bottomPipe;
    private int x, gapY;
    private int width, height;
    private final int GAP = 400;
    private final int SPEED = 12;
    private boolean passed = false;

    public Pipe(Context context, int startX, int gapY) {
        topPipe = BitmapFactory.decodeResource(context.getResources(), R.drawable.pipe_top);
        bottomPipe = BitmapFactory.decodeResource(context.getResources(), R.drawable.pipe_bottom);
        this.x = startX;
        this.gapY = gapY;
        width = topPipe.getWidth();
        height = topPipe.getHeight();
    }

    public void update() {
        x -= SPEED;
    }

    public void draw(Canvas canvas) {
        canvas.drawBitmap(topPipe, x, gapY - GAP - topPipe.getHeight(), null);
        canvas.drawBitmap(bottomPipe, x, gapY + GAP, null);
    }

    public boolean collidesWith(Bird bird) {
        Rect birdRect = bird.getRect();
        Rect topRect = new Rect(x, gapY - GAP - topPipe.getHeight(), x + width, gapY - GAP);
        Rect bottomRect = new Rect(x, gapY + GAP, x + width, gapY + GAP + bottomPipe.getHeight());
        return Rect.intersects(birdRect, topRect) || Rect.intersects(birdRect, bottomRect);
    }

    public int getX() {
        return x;
    }

    public int getWidth() {
        return width;
    }

    public boolean isPassed() {
        return passed;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}
