package edu.io;

import edu.io.token.GoldToken;
import edu.io.token.PlayerToken;
import edu.io.token.Token;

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
        if (amount > gold) {
            throw new IllegalArgumentException("Gold cannot go below 0");
        }
        gold -= amount;
    }

    public void interactWithToken(Token t) {
        if (t instanceof GoldToken goldToken) {
            gainGold(goldToken.amount());
        }
    }
}