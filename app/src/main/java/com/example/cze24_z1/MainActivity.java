package com.example.cze24_z1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int DICE_COUNT = 5;
    private static final int MAX_DICE_VALUE = 6;

    private static final int[] DICE_IMAGES = {
            R.drawable.k1, R.drawable.k2, R.drawable.k3,
            R.drawable.k4, R.drawable.k5, R.drawable.k6
    };

    private final Random random = new Random();
    private final ImageView[] diceImageViews = new ImageView[DICE_COUNT];

    private TextView rollScoreTextView;
    private TextView gameScoreTextView;
    private int gameScore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        resetGame();
    }

    private void initViews() {
        diceImageViews[0] = findViewById(R.id.dice1ImageView);
        diceImageViews[1] = findViewById(R.id.dice2ImageView);
        diceImageViews[2] = findViewById(R.id.dice3ImageView);
        diceImageViews[3] = findViewById(R.id.dice4ImageView);
        diceImageViews[4] = findViewById(R.id.dice5ImageView);

        rollScoreTextView = findViewById(R.id.rollScoreTextView);
        gameScoreTextView = findViewById(R.id.gameScoreTextView);

        Button rollButton = findViewById(R.id.rollButton);
        Button resetButton = findViewById(R.id.resetButton);

        rollButton.setOnClickListener(view -> rollDice());
        resetButton.setOnClickListener(view -> resetGame());
    }

    private void rollDice() {
        int[] diceValues = new int[DICE_COUNT];

        for (int i = 0; i < DICE_COUNT; i++) {
            diceValues[i] = random.nextInt(MAX_DICE_VALUE) + 1;
            diceImageViews[i].setImageResource(DICE_IMAGES[diceValues[i] - 1]);
        }

        int rollScore = calculateRollScore(diceValues);
        gameScore += rollScore;

        rollScoreTextView.setText("Wynik tego losowania: " + rollScore);
        gameScoreTextView.setText("Wynik gry: " + gameScore);
    }

    private int calculateRollScore(int[] diceValues) {
        int[] occurrences = new int[MAX_DICE_VALUE + 1];
        for (int value : diceValues) {
            occurrences[value]++;
        }

        int score = 0;
        for (int value = 1; value <= MAX_DICE_VALUE; value++) {
            if (occurrences[value] >= 2) {
                score += value * occurrences[value];
            }
        }
        return score;
    }

    private void resetGame() {
        for (ImageView diceImageView : diceImageViews) {
            diceImageView.setImageResource(R.drawable.question);
        }

        gameScore = 0;
        rollScoreTextView.setText("Wynik tego losowania: 0");
        gameScoreTextView.setText("Wynik gry: 0");
    }
}