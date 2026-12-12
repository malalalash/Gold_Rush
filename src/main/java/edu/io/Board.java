package edu.io;

import edu.io.token.EmptyToken;
import edu.io.token.Token;

import java.util.Random;

public class Board {


    public record Coords(int col, int row) {
    }

    private final Token[][] board;
    private static final int DEFAULT_SIZE = 8;
    public final int size;

    public Board() {
        this(DEFAULT_SIZE);
    }

    public Board(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Please provide bigger size of the board!");
        }
        this.size = size;
        this.board = new Token[size][size];
        clean();
    }

    public int size() {
        return size;
    }

    public void clean() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                board[row][col] = new EmptyToken();
            }
        }
    }

    public boolean isInside(int col, int row) {
        return col >= 0 && col < size && row >= 0 && row < size;
    }

    public void display() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                System.out.print(board[row][col].label() + " ");
            }
            System.out.println();
        }
    }


    public void placeToken(int col, int row, Token token) {
        checkBounds(col, row);
        board[row][col] = token;
    }

    public Token peekToken(int col, int row) {
        checkBounds(col, row);
        return board[row][col];
    }

    public Coords placeForPlayer() {
        return getAvailableSquare();
    }

    public Coords getAvailableSquare() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (board[row][col] instanceof EmptyToken) {
                    return new Coords(col, row);
                }
            }
        }
        throw new IllegalStateException("No free square on the board");
    }

    private void checkBounds(int col, int row) {
        if (!isInside(col, row)) {
            throw new IllegalArgumentException("Pos (" + col + ", " + row + ") is out of bounds");
        }
    }
}
