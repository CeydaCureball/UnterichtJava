package Hausaufgabe_20251208;

import java.util.ArrayList;

public class ToDoListe {

    public static void main(String[] args) {

        ArrayList<Aufgaben> meineListe = new ArrayList<>();

        todoListe(meineListe);

        aufgaben(meineListe);

    }
    public static void todoListe(ArrayList<Aufgaben> meineListe) {
        meineListe.add(new Aufgaben("Home", "Sauber machen", "2025-12-08", "10:00"));
        meineListe.add(new Aufgaben("Schule", "Wiederholen", "2025-12-08", "14:00"));
        meineListe.add(new Aufgaben("Freizeit", "Sport treiben", "2025-12-08", "18:00"));
    }

    public static void aufgaben(ArrayList<Aufgaben> meineListe) {
        System.out.println("--- Meine To-Do Liste ---");
        listeAnzeigen(meineListe);

        System.out.println("\n--- Feature 1: 2.Aufgabe erledigt ---");
        meineListe.get(1).erledigen();
        listeAnzeigen(meineListe);

        System.out.println("\n--- Feature 2: 3.Aufgabe gelöscht ---");
        meineListe.remove(2);
        listeAnzeigen(meineListe);


        System.out.println("\n--- Feature 3: Aufgaben nach Datum & Uhrzeit sortieren ---");
        sortiereNachDatumUhrzeit(meineListe);
        listeAnzeigen(meineListe);

        System.out.println("\n--- Feature 4: Neue Aufgabe hinzugefügt ---");
        meineListe.add(new Aufgaben("Lernen", "Java lernen", "2025-12-08", "16:00"));
        listeAnzeigen(meineListe);


        System.out.println("\n--- Feature 5: Suche nach 'Einkaufen gehen' ---");
        String gesuchteAufgabe = "Nach der Schule gehen Einkaufen";
        boolean gefunden = false;

        for (Aufgaben a : meineListe) {
            // Hier nutzen wir equals(), um den Text zu vergleichen!
            if (a.getText().equals(gesuchteAufgabe)) {
                System.out.println("\n Gefunden! Hier sind die Details: " + a.anzeigen());
                gefunden = true;
            }
        }

        if (!gefunden) {
            System.out.println("Aufgabe nicht gefunden.");
        }

        listeAnzeigen(meineListe);
    }
    public static void listeAnzeigen(ArrayList<Aufgaben> liste) {
        for (Aufgaben a : liste) {
            System.out.println("\n" + a.anzeigen());
        }
    }

    public static void sortiereNachDatumUhrzeit(ArrayList<Aufgaben> meineListe) {
        //Hier nutze ich  Lambda um Datum und Zeit zu sortieren (einfach)

        meineListe.sort((a1, a2) -> {
            int datumVergleich = a1.getDatum().compareTo(a2.getDatum());
            return (datumVergleich != 0) ? datumVergleich : a1.getZeit().compareTo(a2.getZeit());
        });
    }
}
