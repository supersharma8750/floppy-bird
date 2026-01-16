package com.example.flappy;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GameView extends SurfaceView implements SurfaceHolder.Callback {

    private GameThread thread;
    private Bird bird;
    private Background background;
    private ArrayList<Pipe> pipes;
    private int score = 0;
    private boolean gameOver = false;
    private Paint scorePaint;
    private Paint gameOverPaint;
    private Random random;

    public GameView(Context context) {
        super(context);
        getHolder().addCallback(this);
        thread = new GameThread(getHolder(), this);
        setFocusable(true);

        random = new Random();
        pipes = new ArrayList<>();

        scorePaint = new Paint();
        scorePaint.setColor(Color.WHITE);
        scorePaint.setTextSize(80);
        scorePaint.setTextAlign(Paint.Align.LEFT);

        gameOverPaint = new Paint();
        gameOverPaint.setColor(Color.RED);
        gameOverPaint.setTextSize(100);
        gameOverPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        bird = new Bird(getContext());
        background = new Background(getContext());
        pipes.clear();
        score = 0;
        gameOver = false;
        thread.setRunning(true);
        thread.start();
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {}

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        boolean retry = true;
        thread.setRunning(false);
        while (retry) {
            try {
                thread.join();
                retry = false;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            if (gameOver) {
                resetGame();
            } else {
                bird.flap();
            }
        }
        return true;
    }

    public void resetGame() {
        bird = new Bird(getContext());
        pipes.clear();
        score = 0;
        gameOver = false;
    }

    public void update() {
        if (!gameOver) {
            bird.update();

            // Spawn pipes
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < getWidth() - 400) {
                int gapY = random.nextInt(getHeight() - 400) + 200;
                pipes.add(new Pipe(getContext(), getWidth(), gapY));
            }

            Iterator<Pipe> it = pipes.iterator();
            while (it.hasNext()) {
                Pipe pipe = it.next();
                pipe.update();

                // Collision detection
                if (pipe.collidesWith(bird)) {
                    gameOver = true;
                }

                // Increase score
                if (!pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                    pipe.setPassed(true);
                    score++;
                }

                // Remove off-screen pipes
                if (pipe.getX() + pipe.getWidth() < 0) {
                    it.remove();
                }
            }

            // Bird hits the ground or flies off screen
            if (bird.getY() > getHeight() - 100 || bird.getY() < 0) {
                gameOver = true;
            }
        }
    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (canvas != null) {
            background.draw(canvas);

            for (Pipe pipe : pipes) {
                pipe.draw(canvas);
            }

            bird.draw(canvas);

            canvas.drawText("Score: " + score, 50, 100, scorePaint);

            if (gameOver) {
                canvas.drawText("Game Over", getWidth() / 2f, getHeight() / 2f, gameOverPaint);
                canvas.drawText("Tap to Restart", getWidth() / 2f, getHeight() / 2f + 120, scorePaint);
            }
        }
    }
}
