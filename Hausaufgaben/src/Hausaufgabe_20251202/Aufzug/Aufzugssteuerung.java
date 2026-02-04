package Hausaufgabe_20251202.Aufzug;

import java.util.Scanner;

public class Aufzugssteuerung {

    public static void main (String[] args) {


        Scanner scanner = new Scanner(System.in);
        Aufzug aufzug = new Aufzug();

        System.out.println("Herzlich Willkommen!!!");
        while (true) {
            System.out.println("Aufzug ist aktuell auf Etage " + aufzug.getAktuelleEtage());
            System.out.println("Geben Sie die Ziel-Etage (0-5) ein oder 'exit' zum Beenden:");


            String eingabe = scanner.nextLine();
            if (eingabe.equalsIgnoreCase("exit")) {
                System.out.println("Aufzug wird ausgeschaltet.");
                break;
            }

            int zielNummer = Integer.parseInt(eingabe);

            if (!aufzug.istGueltigeEtage(zielNummer)) {
                System.out.println("Ungültige Etage! Bitte zwischen 0 und 5 wählen.");
                continue;
            }

            Etage zielEtage = new Etage(zielNummer);

            aufzug.fahreZu(zielEtage);

        }
        scanner.close();
    }

}
