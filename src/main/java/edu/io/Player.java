package edu.io;

import edu.io.token.PlayerToken;

public class Player {
    private PlayerToken token;
    private int gold = 0;

    public void assignToken(PlayerToken token) {
        this.token = token;
    }

    public PlayerToken token() {
        return token;
    }

    public int getGold() { return gold; }
}