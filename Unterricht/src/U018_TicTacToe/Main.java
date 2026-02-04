package U018_TicTacToe;

import java.util.Scanner;

public class Main {
    // Spiellogik
    public static void main(String[] args) {
        // wir erzeugen 2 Player objects
        Player player1 = new Player("❌", "Player 1");
        Player player2 = new Player("⭕", "Player 2");
        Player[] players = {player1, player2};

        int playerIsOn = 0; // Zug war erfolgreich -> playerIsOn++;
        Board board = new Board(3);

        Scanner scanner = new Scanner(System.in);

        int row;
        int col;

        boolean gameOver = false;

        // game loop
        while (!gameOver) {
            board.printBoard();

            System.out.printf("\n%s is on!\n", players[playerIsOn].getName());

            /* TODO
             * Behandle folgende Fehler:
             * - Benutzer gibt eine Zahl kleiner 0 oder größer 2 an
             * - Benutzer gibt einen Buchstaben statt einer Zahl an
             * für row und col
             */

            System.out.print("Wähle eine Reihe [0-2]: ");
            row = scanner.nextInt();

            System.out.print("Wähle eine Spalte [0-2]: ");
            col = scanner.nextInt();

            board.makeMove(row, col, players[playerIsOn].getSymbol());

            // Abbruchbedingung -> Spiel ist unentschieden
            if (board.checkDraw()) {
                board.printBoard();
                System.out.println("\nSchade unentschieden!");
                gameOver = true;
            }

            // Spieler wird gewechselt
            playerIsOn = playerIsOn == 0 ? 1 : 0;
        }
    }
}
