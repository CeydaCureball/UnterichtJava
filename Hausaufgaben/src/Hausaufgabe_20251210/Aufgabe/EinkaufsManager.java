package Hausaufgabe_20251210.Aufgabe;

import java.util.ArrayList;
import java.util.Scanner;

public class EinkaufsManager {


    public static Scanner input = new Scanner(System.in);

    public void artikelHinzufuegenDefault(ArrayList<Einkaufsartikel> artikelListe) {
        artikelListe.add(new Einkaufsartikel("Milch", "2 Liter", 1.49, "Getränke"));
        artikelListe.add(new Einkaufsartikel("Brot", "1 Stück", 2.50, "Backwaren"));
        artikelListe.add(new Einkaufsartikel("Äpfel", "6 Stück", 3.20, "Obst"));
    }

    public  void artikelAnzeigen(ArrayList<Einkaufsartikel> artikelListe) {
        if (artikelListe.isEmpty()) {
            System.out.println("Keine Kontakte gespeichert.");
            return;
        }

        for (Einkaufsartikel a : artikelListe) {
            System.out.println("\n" + a.toString());
        }
    }
    public  void neuArtikelHinzufuegen(ArrayList<Einkaufsartikel> artikelListe) {
        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print("Menge: ");
        String menge = input.nextLine();

        System.out.print("Preis: ");

        String preisEingabe = input.nextLine().replace(",", ".");
        double preis = Double.parseDouble(preisEingabe);

        System.out.print("Kategorie: ");
        String kategorie = input.nextLine();

        artikelListe.add(new Einkaufsartikel(name, menge,preis,kategorie));

        System.out.println("Artikel hinzugefügt!");

        artikelAnzeigen(artikelListe);
    }

    public void artikelLoschen(ArrayList<Einkaufsartikel>artikelListe, String name) {

        Einkaufsartikel gefunden = kurzSuchen(name,artikelListe);

        if (gefunden != null) {
            artikelListe.remove(gefunden);
            System.out.println("Der Artikel wurde gelöscht!");
        } else {
            System.out.println("Artikel nicht gefunden.");
        }
        artikelAnzeigen(artikelListe);
    }
    public void artikelSuchen(String name,ArrayList<Einkaufsartikel>artikelListe) {

        Einkaufsartikel artikel = kurzSuchen(name,artikelListe);
        if (artikel != null) {
            System.out.println("\n--- Artikel gefunden ---");
            System.out.println("Name: " + artikel.getName());
            System.out.println("Menge: " + artikel.getMenge());
            System.out.println("Preis: " + artikel.getPreis());
            System.out.println("Kategorie: " + artikel.getKategorie());
            System.out.println("-------------------------\n");
        }
        else{
            System.out.println("Kein Artikel mit diesem Namen gefunden.");
        }
    }

    public Einkaufsartikel kurzSuchen(String name,ArrayList<Einkaufsartikel>artikelListe) {
        for (Einkaufsartikel artikel : artikelListe) {
            if (artikel.getName().equalsIgnoreCase(name)) {
                return artikel;
            }
        }
        return null;
    }
}




