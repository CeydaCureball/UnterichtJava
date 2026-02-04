package U016_ExceptionHandling;

import java.util.ArrayList;
import java.util.Scanner;

public class KontaktManager {

    public static Scanner input = new Scanner(System.in);

    public void kontaktHinzufugen(ArrayList<Kontakt> kontaktliste) {
        kontaktliste.add(new Kontakt("Mert", 1762345, "mert@example.com", "Berlin"));
        kontaktliste.add(new Kontakt("Sophia", 1762346, "sophia@example.com", "Hamburg"));
        kontaktliste.add(new Kontakt("Jonas", 1762347, "jonas@example.com", "München"));
    }

    public void kontakteAnzeigen(ArrayList<Kontakt> kontaktliste) {
        if (kontaktliste == null || kontaktliste.isEmpty()) {
            System.out.println("Keine Kontakte gespeichert.");
            return;
        }

        for (Kontakt a : kontaktliste) {
            System.out.println("\n" + a);
        }
    }

    public void neueKontakteHinzufuegen(ArrayList<Kontakt> kontaktliste) {

        try {
            if (kontaktliste == null) {
                throw new NullPointerException("Kontaktliste ist null.");
            }

            System.out.print("Name: ");
            String name = input.nextLine();
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name darf nicht leer sein."); //Falscher Parameter  eingeben
            }

            System.out.print("Telefonnummer: ");
            String telInput = input.nextLine();
            int telefonnummer = Integer.parseInt(telInput);

            System.out.print("E-Mail: ");
            String email = input.nextLine();
            if (!email.contains("@")) {
                throw new IllegalArgumentException("Ungültige E-Mail-Adresse.");
            }

            System.out.print("Wohnort: ");
            String wohnort = input.nextLine();
            if (wohnort.trim().isEmpty()) {
                throw new IllegalArgumentException("Wohnort darf nicht leer sein.");
            }

            kontaktliste.add(new Kontakt(name, telefonnummer, email, wohnort));
            System.out.println("Kontakt hinzugefügt!");

        } catch (NumberFormatException e) {
            System.out.println("Fehler: Telefonnummer muss eine Zahl sein.");

        } catch (IllegalArgumentException e) {
            System.out.println("Eingabefehler: " + e.getMessage());

        } catch (NullPointerException e) {
            System.out.println("Systemfehler: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unbekannter Fehler aufgetreten.");
        }
    }

    public void kontakteLoschen(ArrayList<Kontakt> kontaktliste) {

        try {
            if (kontaktliste == null || kontaktliste.isEmpty()) {
                throw new IllegalStateException("Keine Kontakte zum Löschen vorhanden.");
            }

            for (int i = 0; i < kontaktliste.size(); i++) {
                System.out.println(i + ": " + kontaktliste.get(i).getName());
            }

            System.out.print("Index des Kontakts zum Löschen: ");
            int index = Integer.parseInt(input.nextLine());

            if (index < 0 || index >= kontaktliste.size()) {
                throw new IndexOutOfBoundsException("Ungültiger Index.");
            }

            Kontakt removed = kontaktliste.remove(index);
            System.out.println("Kontakt '" + removed.getName() + "' gelöscht.");

        } catch (NumberFormatException e) {
            System.out.println("Fehler: Bitte eine Zahl eingeben.");

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    public void kontakteSuchen(ArrayList<Kontakt> liste) {

        try {
            if (liste == null || liste.isEmpty()) {
                throw new IllegalStateException("Keine Kontakte zum Suchen vorhanden.");
            }

            System.out.print("Name des Kontakts zum Suchen: ");
            String name = input.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException("Suchname darf nicht leer sein.");
            }

            boolean gefunden = false;

            for (Kontakt kontakt : liste) {
                if (kontakt.getName().equalsIgnoreCase(name)) {
                    gefunden = true;

                    System.out.println("\n--- Kontakt gefunden ---");
                    System.out.println(kontakt);
                    System.out.println("-------------------------");
                }
            }

            if (!gefunden) {
                System.out.println("Kein Kontakt mit diesem Namen gefunden.");
            }

        } catch (IllegalArgumentException  e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }
}
