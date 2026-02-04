package U018_TicTacToe;

public class Board {
    private int boardSize;
    private String[][] board;

    public Board(int boardSize) {

        this.boardSize = boardSize; // 3
        createEmptyBoard();
    }

    // initialize an empty board filled with " "
    private void createEmptyBoard() {
        // reservieren einen 3x3 Platz im Speicher für das Array
        board = new String[boardSize][boardSize];

        // wir füllen alle Reihen und Spalten mit " "
        // erste for Schleife ist die "Reihenebene"
        for (int row = 0; row < boardSize; row++) {
            // zweite Schleife ist für die Spalten in der jeweiligen Reihe
            for (int col = 0; col < boardSize; col++) {
                board[row][col] = "  ";
            }
        }
    }

    // print the board in the console
    public void printBoard() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (col == boardSize - 1) System.out.print(board[row][col]);
                else System.out.print(board[row][col] + " | ");
            }
            if (row != boardSize - 1) System.out.println("\n-------------");
        }
    }

    // let the Player make a move
    public boolean makeMove(int row, int col, String playerSymbol) {
        board[row][col] = playerSymbol;
        return false;
    }

    // check for a Draw
    public boolean checkDraw() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col].equals("  ")) return false;
            }
        }
        return true;
    }

    // TODO check if the player won
    // nimm dir das Miro zur Hand, welche Gewinnmöglichkeiten es gibt
    public boolean checkWin(String playerSymbol) {
        return false;
    }
}
