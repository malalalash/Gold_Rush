package edu.io;

import edu.io.token.PlayerToken;

import java.util.Scanner;

public class Game {
    private final Board board;
    private Player player;

    public Game() {
        this.board = new Board();
    }

    public Game(Board board) {
        this.board = board;
    }

    public Game(int boardSize) {
        this.board = new Board(boardSize);
    }

    public void join(Player player) {
        Board.Coords coords = board.placeForPlayer();

        PlayerToken token = new PlayerToken(board, coords.col(), coords.row());
        player.assignToken(token);
        this.player = player;
    }

    public void start() {
        if (player == null) {
            throw new IllegalStateException("There must be player");
        }
        board.display();

        System.out.println("w - up, s - down, a - left, d - right, q - quit");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            if (!scanner.hasNextLine()) {
                return;
            }

            String input = scanner.nextLine().trim().toLowerCase();
            PlayerToken.Move move;
            switch (input) {
                case "a" -> move = PlayerToken.Move.LEFT;
                case "d" -> move = PlayerToken.Move.RIGHT;
                case "s" -> move = PlayerToken.Move.DOWN;
                case "w" -> move = PlayerToken.Move.UP;
                case "q" -> {
                    return;
                }
                default -> {
                    System.out.println("ILLEGAL MOVE");
                    continue;
                }
            }

            try {
                player.token().move(move);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            board.display();
            System.out.println("Gold: " + player.gold());
        }

    }

    public Board getBoard() {
        return board;
    }
}