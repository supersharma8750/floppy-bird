package com.example.flappy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;

public class Background {
    private Bitmap bg;

    public Background(Context context) {
        bg = BitmapFactory.decodeResource(context.getResources(), R.drawable.background);
    }

    public void draw(Canvas canvas) {
        canvas.drawBitmap(bg, 0, 0, null);
    }
}
