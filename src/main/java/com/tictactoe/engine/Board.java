package com.tictactoe.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Board {


    // ==================== CONSTANTS ====================

    public static final int EMPTY = 0;
    public static final int PLAYER_X = 1;
    public static final int PLAYER_O = -1;

    // ==================== INSTANCE VARIABLES ====================
    private final int[] cells = new int[9];
    private int currentPlayer = PLAYER_X;
    private int moveCount = 0;


    // ==================== PUBLIC GETTERS ====================
    public int getCell(int index) {

        validateIndex(index);
        return cells[index];

    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public int getMoveCount() {
        return moveCount;
    }


    // ==================== PUBLIC QUERY METHODS ====================

    public int checkWinner() {

        int winner;

        winner = checkLine(0, 1, 2);
        if (winner != EMPTY) return winner;

        winner = checkLine(3, 4, 5);
        if (winner != EMPTY) return winner;

        winner = checkLine(6, 7, 8);
        if (winner != EMPTY) return winner;

        winner = checkLine(0, 3, 6);
        if (winner != EMPTY) return winner;

        winner = checkLine(1, 4, 7);
        if (winner != EMPTY) return winner;

        winner = checkLine(2, 5, 8);
        if (winner != EMPTY) return winner;

        winner = checkLine(0, 4, 8);
        if (winner != EMPTY) return winner;

        winner = checkLine(2, 4, 6);
        if (winner != EMPTY) return winner;

        return EMPTY;
    }


    public boolean isDraw() {
        return moveCount == cells.length && checkWinner() == EMPTY;
    }

    public boolean isLegalMove(int index) {

        if (index < 0 || index >= cells.length) {
            return false;
        }

        if (cells[index] != EMPTY) {
            return false;
        }

        return checkWinner() == EMPTY;
    }

    public List<Integer> getLegalMoves() {

        List<Integer> legalMoves = new ArrayList<>();

        for (int index = 0; index < cells.length; index++) {
            if (isLegalMove(index)) {
                legalMoves.add(index);
            }
        }

        return legalMoves;
    }

    public boolean isGameOver() {

        boolean winner = checkWinner() != EMPTY;

        return winner || isDraw();
    }



    //==================== PUBLIC MOVE-MANAGEMENT METHODS ====================

    public void makeMove(int index) {

        validateIndex(index);

        if (!isLegalMove(index)) {
            throw new IllegalArgumentException(
                    "Illegal move at index: " + index
            );
        }

        cells[index] = currentPlayer;
        moveCount++;
        currentPlayer = -currentPlayer;
    }


    public void undoMove(int index) {

        validateIndex(index);

        if (cells[index] == EMPTY) {
            throw new IllegalArgumentException("Cannot undo an empty cell: " + index);
        }

        if (cells[index] != -currentPlayer) {
            throw new IllegalArgumentException("Cannot undo a move out of order: " + index);
        }

        cells[index] = EMPTY;

        moveCount--;
        currentPlayer = -currentPlayer;
    }

    public void reset() {

        Arrays.fill(cells, EMPTY);

        moveCount = 0;
        currentPlayer = PLAYER_X;
    }



    // ==================== PRIVATE HELPER METHODS ====================

    private int checkLine(int firstIndex, int secondIndex, int thirdIndex) {

        int firstCell = cells[firstIndex];
        int secondCell = cells[secondIndex];
        int thirdCell = cells[thirdIndex];

        if (firstCell != EMPTY
               && firstCell == secondCell
               && secondCell == thirdCell) {
            return firstCell;
        }

        return EMPTY;
    }

    private void validateIndex(int index) {

        if (index < 0 || index >= cells.length) {
            throw new IllegalArgumentException(
                    "Invalid index: " + index
            );
        }
    }

}
