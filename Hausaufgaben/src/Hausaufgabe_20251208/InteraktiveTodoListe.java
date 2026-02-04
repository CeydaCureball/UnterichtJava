package Hausaufgabe_20251208;
import java.util.ArrayList;
import java.util.Scanner;

public class InteraktiveTodoListe {

    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Aufgaben> meineListe = new ArrayList<>();

        todoListe(meineListe);

        wahlen(meineListe);

    }

    public static void wahlen(ArrayList<Aufgaben> meineListe) {
        while (true) {
            System.out.println("\n --- To-Do Liste ---");
            System.out.println("\n1: Neue Aufgabe hinzufügen");
            System.out.println("2: Alle Aufgaben anzeigen");
            System.out.println("3: Aufgabe entfernen");
            System.out.println("4: Aufgabe erledigt");
            System.out.println("5: Beenden");
            System.out.print("Wähle eine Option: ");

            String wahl = input.nextLine();

            switch (wahl) {
                case "1":
                    neueAufgabeHinzufuegen(meineListe);
                    break;
                case "2":
                    listeAnzeigen(meineListe);
                    break;
                case "3":
                    aufgabeEntfernen(meineListe);
                    break;
                case "4":
                    aufgabeErledigt(meineListe);
                case "5":
                    System.out.println("Programm beendet.");
                    input.close();
                    return;
                default:
                    System.out.println("Ungültige Option, bitte erneut versuchen!");
            }
        }
    }

    public static void todoListe(ArrayList<Aufgaben> meineListe) {

        meineListe.add(new Aufgaben("Home", "Sauber machen ", "2025-12-08", "10:00"));
        meineListe.add(new Aufgaben("Schule", "Wiederholen", "2025-12-08", "14:00"));
        meineListe.add(new Aufgaben("Freizeit", "Sport treiben", "2025-12-08", "18:00"));

    }

    public static void neueAufgabeHinzufuegen(ArrayList<Aufgaben> liste) {
        System.out.print("Kategorie: ");
        String kategorie = input.nextLine();

        System.out.print("Text: ");
        String text = input.nextLine();

        System.out.print("Datum (YYYY-MM-DD): ");
        String datum = input.nextLine();

        System.out.print("Uhrzeit (HH:MM): ");
        String zeit = input.nextLine();

        liste.add(new Aufgaben(kategorie, text, datum, zeit));

        listeAnzeigen(liste);
        System.out.println("Aufgabe hinzugefügt!");
    }


    public static void aufgabeEntfernen(ArrayList<Aufgaben> liste) {
        if (liste.isEmpty()) {
            System.out.println("Keine Aufgaben zum Entfernen.");
            return;
        }
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(i + ": " + liste.get(i).getkategorie());
        }
        System.out.print("Index der Aufgabe zum Löschen: ");
        String eingabe = input.nextLine();

        int index = Integer.parseInt(eingabe);
        if (index >= 0 && index < liste.size()) {
            Aufgaben removed = liste.remove(index);
            System.out.println("Aufgabe '" + removed.getkategorie() + "' entfernt.");
            listeAnzeigen(liste);
        } else {
            System.out.println("Ungültiger Index!");
            listeAnzeigen(liste);
        }
    }

    public static void aufgabeErledigt(ArrayList<Aufgaben> liste) {
        if (liste.isEmpty()) {
            System.out.println("Keine Aufgaben zum Erledigen.");
            return;
        }
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(i + ": " + liste.get(i).getkategorie());
        }

        System.out.print("Index der Aufgabe zum Erledigen: ");
        String eingabe = input.nextLine();
        int index = Integer.parseInt(eingabe);

        if (index >= 0 && index < liste.size()) {
            Aufgaben ausgewahlt = liste.get(index);
            ausgewahlt.erledigen();
            System.out.println("Aufgabe '" + ausgewahlt.getkategorie() + "' wurde als ´ done ´ markiert.");

            listeAnzeigen(liste);
        }
    }
    public static void listeAnzeigen(ArrayList<Aufgaben> liste) {

        if (liste.isEmpty()) {
            System.out.println("Keine Aufgaben vorhanden.");
        } else {
            for (Aufgaben a : liste) {
                System.out.println("\n" + a.anzeigen());
            }
        }
    }

}
