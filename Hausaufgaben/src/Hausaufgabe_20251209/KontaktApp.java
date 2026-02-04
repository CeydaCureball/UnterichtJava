package Hausaufgabe_20251209;

import java.util.ArrayList;
import java.util.Scanner;

public class KontaktApp {

    public static Scanner input = new Scanner(System.in);
    static KontaktManager kontaktManager = new KontaktManager();

    public static void main(String[] args) {

        ArrayList<Kontakt> kontaksListe = new ArrayList<>();
        kontaktManager.kontaktHinzufugen(kontaksListe);
        menuWaehlen(kontaksListe);
    }

    public static void menuWaehlen(ArrayList<Kontakt> kontaksListe) {
        while (true) {
            System.out.println("\n --- Addressbuch ---");
            System.out.println("\n1: Neue Kontakt hinzufügen");
            System.out.println("2: Alle Kontakte anzeigen");
            System.out.println("3: Kontakte suchen");
            System.out.println("4: Kontakte löschen");
            System.out.println("5: Beenden");
            System.out.print("Wähle eine Option: ");

            String wahl = input.nextLine();

            switch (wahl) {
                case "1":
                    kontaktManager.neueKontakteHinzufuegen(kontaksListe);
                    break;
                case "2":
                    kontaktManager.kontakteAnzeigen(kontaksListe);
                    break;
                case "3":
                    kontaktManager.kontakteSuchen(kontaksListe);
                    break;
                case "4":
                    kontaktManager.kontakteLoschen(kontaksListe);
                    break;
                case "5":
                    System.out.println("Programm beendet.");
                    input.close();
                    return;
                default:
                    System.out.println("Ungültige Option, bitte erneut versuchen!");
            }
        }
    }
}
