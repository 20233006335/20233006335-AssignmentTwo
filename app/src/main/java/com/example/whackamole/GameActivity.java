package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Game screen. Passes the nine mole views and the score views to GameLogic.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        int[] holeIds = {
                R.id.iv_without_mole_01,
                R.id.iv_without_mole_02,
                R.id.iv_without_mole_03,
                R.id.iv_without_mole_04,
                R.id.iv_without_mole_05,
                R.id.iv_without_mole_06,
                R.id.iv_without_mole_07,
                R.id.iv_without_mole_08,
                R.id.iv_without_mole_09
        };

        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int id : holeIds) {
            moleViews.add(findViewById(id));
        }

        TextView scoreTextView = findViewById(R.id.tv_score_text);
        TextView timerTextView = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreTextView, timerTextView);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
        super.onDestroy();
    }
}
