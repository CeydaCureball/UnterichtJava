package Hausaufgabe_20251210.Aufgabe;

public class Einkaufsartikel {
    private String name;
    private String menge;
    private double preis;
    private String kategorie;

    public Einkaufsartikel(String name, String menge, double preis, String kategorie) {
        this.name = name;
        this.menge = menge;
        this.preis = preis;
        this.kategorie = kategorie;
    }

    public String getName() {
        return name;
    }

    public String getMenge() {
        return menge;
    }
    public double getPreis() {
        return preis;
    }
    public String getKategorie() {
        return kategorie;
    }


    @Override
    public String toString() {
        return "Artikel: " + name +
                " | Menge: " + menge +
                " | Preis: " + preis + "€" +
                " | Kategorie: " + kategorie
                ;
    }
}
