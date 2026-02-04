package U016_ExceptionHandling;

import java.util.ArrayList;
import java.util.Scanner;

public class KontaktApp {

    public static Scanner input = new Scanner(System.in);
    static KontaktManager kontaktManager = new KontaktManager();

    public static void main(String[] args) {

        ArrayList<Kontakt> kontaksListe = new ArrayList<>();

        try {
            kontaktManager.kontaktHinzufugen(kontaksListe);
            menuWaehlen(kontaksListe);

        } catch (Exception e) {
            System.out.println("Kritischer Fehler im Programm.");

        } finally {
            input.close(); // sehr wichtig
            System.out.println("Scanner geschlossen.");
        }
    }

    public static void menuWaehlen(ArrayList<Kontakt> kontaksListe) {

        boolean running = true;

        while (running) {
            try {
                System.out.println("\n --- Adressbuch ---");
                System.out.println("1: Neuer Kontakt hinzufügen");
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
                        running = false;
                        break;

                    default:
                        throw new IllegalArgumentException("Ungültige Menüauswahl."); //Falscher Parameter  eingeben
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Fehler: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Unbekannter Fehler im Menü.");
            }
        }
    }
}
