package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Controls the timer, mole visibility and score of the game.
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning;
    private Context context;

    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreText,
                     TextView timerText) {

        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        moleHandler = new Handler(Looper.getMainLooper());
        random = new Random();
        moles = new ArrayList<>();

        // Create mole objects and register click listeners.
        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            final int index = i;

            moleViews.get(i).setOnClickListener(
                    v -> onMoleClick(index));
        }
    }

    /**
     * Resets the game and starts the timer and mole loop.
     */
    public void startGame() {
        stopGame();

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = true;

        for (Mole mole : moles) {
            mole.setVisible(false);
        }

        updateScoreText();
        timerTextView.setText("Timer: " + timeRemaining);

        startTimer();
        startMoleLoop();
    }

    /**
     * Runs the countdown and opens the player screen when finished.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining =
                        (int) Math.ceil(millisUntilFinished / 1000.0);

                timerTextView.setText(
                        "Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                if (!isGameRunning) {
                    return;
                }

                isGameRunning = false;
                timeRemaining = 0;
                timerTextView.setText("Timer: 0");

                stopMoleLoop();

                Intent intent = new Intent(
                        context, PlayerActivity.class);

                intent.putExtra("finalScore", currentScore);
                context.startActivity(intent);

                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };

        gameTimer.start();
    }

    /**
     * Displays a mole at a randomly selected position.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {

            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                hideMole();

                int index = random.nextInt(moles.size());
                showMole(index);

                moleHandler.postDelayed(
                        this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }

        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    /**
     * Awards one point when a visible mole is successfully hit.
     * Hiding the mole prevents repeated scoring.
     */
    public void onMoleClick(int index) {
        if (!isGameRunning) {
            return;
        }

        if (index == currentMoleIndex
                && moles.get(index).isVisible()) {

            currentScore++;
            updateScoreText();
            hideMole();
        }
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    /**
     * Stops the game and releases timer callbacks.
     */
    public void stopGame() {
        isGameRunning = false;

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        stopMoleLoop();
    }
}