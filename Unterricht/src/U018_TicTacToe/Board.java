package U018_TicTacToe;

public class Board {
    private int boardSize;
    private String[][] board;
    private final String EMPTY = " ";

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
                board[row][col] = EMPTY;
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
                if (board[row][col].equals(EMPTY)) return false;
            }
        }
        return true;
    }

    // TODO check if the player won
    // nimm dir das Miro zur Hand, welche Gewinnmöglichkeiten es gibt
    public boolean checkWin(String playerSymbol) {

        // Rows
        for (int i = 0; i < boardSize; i++)
            if (board[i][0] == playerSymbol && board[i][1] == playerSymbol && board[i][2] == playerSymbol)
                return true;

        // Colums
        for (int i = 0; i < boardSize; i++)
            if (board[0][i] == playerSymbol && board[1][i] == playerSymbol && board[2][i] == playerSymbol)
                return true;

        // Cross
        if (board[0][0] == playerSymbol && board[1][1] == playerSymbol && board[2][2] == playerSymbol)
            return true;

        if (board[0][2] == playerSymbol && board[1][1] == playerSymbol && board[2][0] == playerSymbol)
            return true;

        return false;
    }

    public boolean placeMove(int row, int col, String symbol) {
        if (board[row][col] == EMPTY) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    public boolean isFull() {
        for (String[] row : board) {
            for (String cell : row) {
                if (cell == EMPTY) return false;
            }
        }
        return true;
    }

}
