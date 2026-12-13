package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the five scores on the leaderboard.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };
        int[] nameIds = {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };
        int[] scoreIds = {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < avatarIds.length; i++) {
            ImageView avatar = findViewById(avatarIds[i]);
            TextView name = findViewById(nameIds[i]);
            TextView score = findViewById(scoreIds[i]);
            View row = (View) avatar.getParent();

            if (i < players.size()) {
                Player player = players.get(i);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(getString(R.string.player_scored, player.getPlayerName()));
                score.setText(String.valueOf(player.getPlayerScore()));
                row.setVisibility(View.VISIBLE);
            } else {
                row.setVisibility(View.GONE);
            }
        }
    }
}
