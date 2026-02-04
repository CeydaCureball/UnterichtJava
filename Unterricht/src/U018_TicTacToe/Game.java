package U018_TicTacToe;

import java.util.Scanner;

public class Game {

    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner scanner;

    public Game() {
        board = new Board(3);
        scanner = new Scanner(System.in);
        initializePlayers();
        currentPlayer = player1;
    }

    private void initializePlayers() {
        String name;

        // Player 1
        while (true) {
            System.out.print("Player 1 name: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name darf nicht leer sein!");
            } else {
                player1 = new Player("❌",name);
                break;
            }
        }

        // Player 2
        while (true) {
            System.out.print("Player 2 name: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println(" Name darf nicht leer sein!");
            } else {
                player2 = new Player("⭕",name);
                break;
            }
        }
    }

    public void startGame() {
        boolean gameOver = false;

        while (!gameOver) {
            board.printBoard();
            playTurn();

            if (board.checkWin(currentPlayer.getSymbol())) {
                board.printBoard();
                System.out.println();
                System.out.println(currentPlayer.getName() + " gewinnt!");
                gameOver = true;
            } else if (board.isFull()) {
                board.printBoard();
                System.out.println();
                System.out.println("Unentschieden!");
                gameOver = true;
            } else {
                switchPlayer();
            }
        }
    }

    private void playTurn() {
        int row;
        int col;
        boolean validMove = false;

        while (!validMove) {
            try {

                System.out.println();
                System.out.print("Wähle eine Reihe [0-2]: ");
                row = scanner.nextInt();

                System.out.print("Wähle eine Spalte [0-2]: ");
                col = scanner.nextInt();

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Zahlen zwischen 0 und 2 eingeben!");
                    continue;
                }

                validMove = board.placeMove(row, col, currentPlayer.getSymbol());

                if (!validMove) {
                    System.out.println("Feld ist bereits belegt!");
                }

            } catch (Exception e) {
                System.out.println(" Ungültige Eingabe! Bitte eine Zahl eingeben.");
                scanner.nextLine();
            }
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
}
