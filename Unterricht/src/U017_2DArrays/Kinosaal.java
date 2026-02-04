package U017_2DArrays;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Kinosaal {

    static char[][] saal = new char[5][10];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        saalErstellen();

        while (true) {
            saalAusgeben();
            platzWaehlen();
        }
    }

    public static void saalErstellen() {
        for (int i = 0; i < saal.length; i++) {
            for (int j = 0; j < saal[i].length; j++) {
                saal[i][j] = '0';
            }
        }
    }

    public static void saalAusgeben() {
        System.out.println(" Leinwand");
        for (int i = 0; i < saal.length; i++) {
            for (int j = 0; j < saal[i].length; j++) {
                System.out.print(saal[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void platzWaehlen() {
        try {
            System.out.print("Welche Reihe (1-5)? ");
            int reihe = scanner.nextInt() - 1;

            System.out.print("Welcher Platz (1-10)? ");
            int platz = scanner.nextInt() - 1;

            // Bereich prüfen
            if (reihe < 0 || reihe >= 5 || platz < 0 || platz >= 10) {
                throw new IllegalArgumentException("Platz außerhalb des Kinosaals!");
            }

            // Platz schon reserviert?
            if (saal[reihe][platz] == 'X') {
                throw new Exception("Platz ist bereits reserviert!");
            }

            // Platz reservieren
            saal[reihe][platz] = 'X';
            System.out.println("Platz erfolgreich reserviert!");

        } catch (IllegalArgumentException e) {
            System.out.println("Fehler: " + e.getMessage());

        } catch (InputMismatchException e) {
            System.out.println("Bitte nur Zahlen eingeben!");
            scanner.next();
        } catch (Exception e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }
}