package edu.io;

import edu.io.token.PlayerToken;

public class Player {
    private PlayerToken token;
    private double gold = 0;

    public void assignToken(PlayerToken token) {
        this.token = token;
    }

    public PlayerToken token() {
        return token;
    }

    public double gold() {
        return gold;
    }

    public void gainGold(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount of gold cannot be negative.");
        }
        gold += amount;
    }

    public void loseGold(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount of gold cannot be negative.");
        }
        gold -= amount;
    }
}