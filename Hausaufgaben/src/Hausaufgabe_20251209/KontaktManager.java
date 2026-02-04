package Hausaufgabe_20251209;

import java.util.ArrayList;
import java.util.Scanner;

public class KontaktManager {

    public static Scanner input = new Scanner(System.in);

    public  void kontaktHinzufugen(ArrayList<Kontakt> kontaktliste) {
        kontaktliste.add(new Kontakt("Mert", 01762345, "mert@example.com", "Berlin"));
        kontaktliste.add(new Kontakt("Sophia", 01762345, "sophia@example.com", "Hamburg"));
        kontaktliste.add(new Kontakt("Jonas", 01762345, "jonas@example.com", "München"));
    }

    public  void kontakteAnzeigen(ArrayList<Kontakt> kontaktliste) {
        if (kontaktliste.isEmpty()) {
            System.out.println("Keine Kontakte gespeichert.");
            return;
        }

        for (Kontakt a : kontaktliste) {
            System.out.println("\n" + a.toString());
        }
    }

    public  void neueKontakteHinzufuegen(ArrayList<Kontakt> kontaktliste) {
        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print("Telefonnummer: ");
        int telefonnummer = input.nextInt();

        System.out.print("E-Mail: ");
        String email = input.nextLine();

        System.out.print("Wohnort: ");
        String wohnort = input.nextLine();

        kontaktliste.add(new Kontakt(name, telefonnummer, email, wohnort));

        System.out.println("Kontakt hinzugefügt!");

        kontakteAnzeigen(kontaktliste);
    }

    public  void kontakteLoschen(ArrayList<Kontakt> kontaktliste) {
        if (kontaktliste.isEmpty()) {
            System.out.println("Keine Kontakte zum Löschen.");
            return;
        }

        for (int i = 0; i < kontaktliste.size(); i++) {
            System.out.println(i + ": " + kontaktliste.get(i).getName());
        }

        System.out.print("Index des Kontakts zum Löschen: ");
        int index = Integer.parseInt(input.nextLine());

        if (index >= 0 && index < kontaktliste.size()) {
            Kontakt removed = kontaktliste.remove(index);
            System.out.println("Kontakt '" + removed.getName() + "' gelöscht.");
        } else {
            System.out.println("Ungültiger Index!");
        }
        kontakteAnzeigen(kontaktliste);
    }

    public  void kontakteSuchen(ArrayList<Kontakt> liste) {
        if (liste.isEmpty()) {
            System.out.println("Keine Kontakte zum Suchen.");
            return;
        }
        kontakteAnzeigen(liste);
        System.out.print("Name des Kontakts zum Suchen: ");
        String name = input.nextLine().trim();

        boolean gefunden = false;

        for (Kontakt kontakt : liste) {
            if (kontakt.getName().equalsIgnoreCase(name)) {
                gefunden = true;

                System.out.println("\n--- Kontakt gefunden ---");
                System.out.println("Name: " + kontakt.getName());
                System.out.println("Telefon: " + kontakt.getTelefonnumer());
                System.out.println("Email: " + kontakt.getEmail());
                System.out.println("Wohnort: " + kontakt.getWohnort());
                System.out.println("-------------------------\n");
            }
        }

        if (!gefunden) {
            System.out.println("Kein Kontakt mit diesem Namen gefunden.");
        }
    }
}
