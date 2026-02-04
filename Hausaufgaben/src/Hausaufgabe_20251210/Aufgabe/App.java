package Hausaufgabe_20251210.Aufgabe;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static Scanner input = new Scanner(System.in);
    public static  EinkaufsManager manager = new EinkaufsManager();

    public static void main(String[] args) {


        ArrayList<Einkaufsartikel> artikelListe = new ArrayList<>();
        manager.artikelHinzufuegenDefault(artikelListe);
        menuWaehlen(artikelListe);
    }

    public static void menuWaehlen(ArrayList<Einkaufsartikel> artikelListe) {
        while (true) {
            System.out.println("\n====== Einkaufslisten-Manager ======");
            System.out.println("1. Artikel hinzufügen");
            System.out.println("2. Alle Artikel anzeigen");
            System.out.println("3. Artikel suchen");
            System.out.println("4. Artikel löschen");
            System.out.println("5. Programm beenden");
            System.out.print("Auswahl: ");

            String wahl = input.nextLine();

            switch (wahl) {
                case "1":
                    manager.neuArtikelHinzufuegen(artikelListe);
                    break;

                case "2":
                    manager.artikelAnzeigen(artikelListe);
                    break;

                case "3":
                    System.out.print("Zu suchender Artikel: ");
                    String suchName = input.nextLine();
                    manager.artikelSuchen(suchName,artikelListe);
                    break;

                case "4":
                    System.out.print("Name des zu löschenden Artikels: ");
                    String loeschName = input.nextLine();
                    manager.artikelLoschen(artikelListe, loeschName);
                    break;

                case "5":
                    System.out.println("Programm wird beendet...");
                    break;

                default:
                    System.out.println("Ungültige Auswahl! Bitte erneut versuchen.");
            }

        }
    }
}