package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Lets the player enter a name and choose an avatar for the score.
 */
public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE = "finalScore";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_label, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    public void onClickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            et_playername.setError(getString(R.string.name_required));
            return;
        }

        int avatarResourceId = getAvatarResourceId(rg_avatar.getCheckedRadioButtonId());
        if (avatarResourceId == 0) {
            Toast.makeText(this, R.string.avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResourceId);
        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    private int getAvatarResourceId(int radioButtonId) {
        if (radioButtonId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        }
        if (radioButtonId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        }
        if (radioButtonId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        }
        if (radioButtonId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        }
        if (radioButtonId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        }
        if (radioButtonId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return 0;
    }
}
