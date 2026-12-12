package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * Stores the name, avatar and score for one completed game.
 */
public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    public Player(String name, Drawable avatar, int score) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
