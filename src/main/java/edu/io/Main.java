package edu.io;

import edu.io.token.GoldToken;
import edu.io.token.PlayerToken;
import edu.io.token.Token;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();

        board.placeToken(4, 3, new GoldToken());
        board.placeToken(1,1, new GoldToken());

        Game game = new Game(board);
        game.join(new Player());

        game.start();

    }
}