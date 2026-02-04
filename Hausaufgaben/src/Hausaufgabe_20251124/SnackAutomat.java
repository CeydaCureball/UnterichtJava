package Hausaufgabe_20251124;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SnackAutomat {
    enum Entscheidung {
        JA(1),
        NEIN(2);

        private final int wert; // 1 veya 2 değerini tutan değişken

        Entscheidung(int wert) {
            this.wert = wert;
        }

        public int getWert() {
            return wert;
        }
    }
    enum ProduktStatus {
        VERFUEGBAR,    // Müsait (Stokta var)
        AUSVERKAUFT    // Tükendi (Stok bitti)
    }
    static class Produkt {
        String name;
        double preis;
        int bestand;

        public Produkt(String name, double preis, int bestand) {
            this.name = name;
            this.preis = preis;
            this.bestand = bestand;
        }
        public ProduktStatus getStatus() {
            if (this.bestand > 0) {
                return ProduktStatus.VERFUEGBAR;
            } else {
                return ProduktStatus.AUSVERKAUFT;
            }
        }
    }
    /*Ich habe eine Klasse namens Produkt definiert.
    Die Klasse enthält die Variablen name, preis und bestand.
    Mit dem Attribut bestand kann ich den aktuellen Lagerbestand jedes Produkts kontrollieren und verwalten.
    */


    static Map<Integer, Produkt> produkt = new HashMap<>();

    public static void main(String[] args) {
// Laden von Daten in eine HashMap (ähnlich einer Datenbank)
        inputSnacks();

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Willkommen beim Snackautomaten (HashMap Version) ---");

        while (true) {
            System.out.println("--- PRODUKTAUSWAHL ---");

            for (Integer key : produkt.keySet()) {
                Produkt p = produkt.get(key);
                System.out.println(key + ". " + p.name + " (" + p.preis + " Euro)");
            }
            System.out.println("0. Beenden");

            System.out.print("Bitte wählen Sie ein Produkt: ");
            int auswahl = scanner.nextInt();

            if (auswahl == 0) break;
            verarbeiteKauf(auswahl, scanner);
        }
        System.out.println("Programm beendet.");

    }

    public static void verarbeiteKauf(int auswahl, Scanner scanner) {

        if (produkt.containsKey(auswahl)) {

            Produkt gewaehltesProdukt = produkt.get(auswahl);

            // Zuerst prüft sie, ob die gewählte Nummer gültig ist und ob das Produkt noch vorrätig ist. (Schritt 0)
            if (gewaehltesProdukt.getStatus() == ProduktStatus.VERFUEGBAR) {

                //Sie zeigt dem Kunden den Namen und den Preis des Produkts an. (Schritt 2)
                System.out.println("---------------------------------");
                System.out.println("Gewählt: " + gewaehltesProdukt.name);
                System.out.println("Preis: " + gewaehltesProdukt.preis + " Euro");

                System.out.print("Wir nehmen nur Kartenzahlung! Kaufen? (1: Ja, 2: Nein): ");
                int bestaetigung = scanner.nextInt();

                if (bestaetigung == Entscheidung.JA.getWert()) {
                    // Sie fragt den Kunden, ob er kaufen möchte.
                    boolean zahlungErfolgreich = kartenzahlung(scanner, gewaehltesProdukt.preis);

                    if (zahlungErfolgreich) {
                        // Wenn die Zahlung erfolgreich ist (true), wird das Produkt ausgegeben (produktAusgeben).
                        produktAusgeben(gewaehltesProdukt);
                    } else { //Falls ein Fehler passiert (kein Bestand oder falsche PIN), informiert sie den Kunden.
                        System.out.println("Zahlung fehlgeschlagen oder abgebrochen.");
                    }

                } else {
                    System.out.println("Vorgang abgebrochen.");
                }

            } else {

                sendeNachricht(gewaehltesProdukt.name);
            }

        } else {

            System.out.println("Ungültige Nummer! Bitte 1-9 wählen.");
        }
    }
    public static void inputSnacks() {
        produkt.put(1, new Produkt("Paprika Chips", 1.80, 5));
        produkt.put(2, new Produkt("Nüsse", 1.20, 5));
        produkt.put(3, new Produkt("Gummibärchen", 0.90, 5));
        produkt.put(4, new Produkt("Schokoriegel", 1.90, 5));
        produkt.put(5, new Produkt("Salzstangen", 0.75, 5));
        produkt.put(6, new Produkt("Kekse", 1.80, 5));
        produkt.put(7, new Produkt("Energieriegel", 1.80, 5));
        produkt.put(8, new Produkt("Bonbons", 0.70, 50)); //
        produkt.put(9, new Produkt("Capri-Sonne", 0.50, 5));
    }



    public static boolean kartenzahlung(Scanner scanner, double betrag) {

        // HINWEIS: Die PIN ist hier  hardcoded um den Workflow (Ablauf) zu simulieren. Keine echte Sicherheitsprüfung.


        System.out.println("--- KARTENZAHLUNG ---");
        System.out.println("Zu zahlender Betrag: " + betrag + " Euro");
        System.out.println("Bitte Karte vorhalten... (Bip!)");

        System.out.print("Bitte PIN eingeben: ");
        int pin = scanner.nextInt();

        if (pin == 1234) {
            System.out.println("Verbindung zur Bank wird hergestellt...");
            System.out.println("Zahlung erfolgreich! ✔");
            return true; //
        } else {
            System.out.println("Falsche PIN! Zahlung abgelehnt. ✘");
            return false; //
        }
    }

    public static void produktAusgeben(Produkt p) {
        double zufall = Math.random();
        if (zufall < 0.05) {
            System.out.println("FEHLER: Stecken geblieben!");
            vibrationsModus();
        } else {
            System.out.println("*KLOP* -> " + p.name);
        }
        p.bestand--;
    }

    public static void sendeNachricht(String produktName) {
        System.out.println("Das Produkt '" + produktName + "' ist leider ausverkauft.");
        System.out.println("Bitte nachfüllen!");
    }
    public static void vibrationsModus() {
        System.out.println("Erfolg! Das Produkt wurde gelöst.");
    }

}