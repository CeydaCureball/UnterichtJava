package Hausaufgabe_20251209_Musterloesung;

import java.util.List;
import java.util.Scanner;

/**
 * Die ContactApp enthält das Hauptprogramm mit main().
 * Sie stellt das Konsolenmenü bereit und kommuniziert mit dem Nutzer.
 * Die App ruft nur die Methoden des ContactManagers auf.
 */
public class ContactApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ContactManager manager = new ContactManager();
        boolean running = true;

        while (running) {

            // Menü anzeigen
            System.out.println("===== Adressbuch =====");
            System.out.println("1) Kontakt hinzufügen");
            System.out.println("2) Alle Kontakte anzeigen");
            System.out.println("3) Kontakt suchen");
            System.out.println("4) Kontakt löschen");
            System.out.println("5) Programm beenden");
            System.out.print("Auswahl: ");

            int input = scanner.nextInt();
            scanner.nextLine();

            switch (input) {

                // Kontakt hinzufügen
                case 1 -> {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Telefonnummer: ");
                    String phone = scanner.nextLine();

                    System.out.print("E-Mail: ");
                    String email = scanner.nextLine();

                    System.out.print("Wohnort: ");
                    String city = scanner.nextLine();

                    Contact c = new Contact(name, phone, email, city);
                    manager.addContact(c);

                    System.out.println("Kontakt hinzugefügt.");
                }

                // Alle anzeigen
                case 2 -> manager.displayContacts();

                // Suche
                case 3 -> {
                    System.out.print("Suchbegriff: ");
                    String search = scanner.nextLine();

                    List<Contact> results = manager.searchContactsByName(search);

                    if (results.isEmpty()) {
                        System.out.println("Keine Treffer.");
                    } else {
                        System.out.println("--- Treffer ---");
                        for (Contact c : results) {
                            System.out.println(c);
                            System.out.println("--------------------");
                        }
                    }
                }

                // Löschen
                case 4 -> {
                    if (manager.getContactCount() == 0) {
                        System.out.println("Keine Kontakte vorhanden.");
                        break;
                    }

                    manager.displayContacts();

                    System.out.print("Nummer des zu löschenden Kontakts: ");
                    String del = scanner.nextLine();

                    try {
                        int idx = Integer.parseInt(del) - 1;
                        if (manager.deleteContactByIndex(idx)) {
                            System.out.println("Kontakt gelöscht.");
                        } else {
                            System.out.println("Ungültige Nummer.");
                        }
                    } catch (Exception e) {
                        System.out.println("Ungültige Eingabe.");
                    }
                }

                // Beenden
                case 5 -> {
                    System.out.println("Programm beendet.");
                    running = false;
                }

                // Falsche Eingabe
                default -> System.out.println("Bitte eine Option zwischen 1–5 auswählen.");
            }

            System.out.println();
        }

        scanner.close();
    }
}
