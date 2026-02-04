package Hausaufgabe_20251127;



public class Slot
{

    Snack inhalt; // Baustelle wie bekommen wir diese Snacks in den Slot z.B. Objekt Knusperflocken, Objekt Rittersport der Sorte SchraubeNuss
    public int kapazitaet;
    public int aktuelleMenge;
    public double preis;

    public Slot()
    {
    }

    public Slot(int kapa, int aktMenge, double pre, Snack inh)
    {
        this.kapazitaet = kapa;
        this.aktuelleMenge = aktMenge;
        this.preis = pre;
        this.inhalt = inh;

    }

    public void infoAnzeigen() {
        System.out.println("--- Slot Info ---");

        if (this.inhalt != null) {
            System.out.println("Produkt: " + this.inhalt.name);
        } else {
            System.out.println("Produkt: Leer");
        }

        System.out.println("Menge: " + aktuelleMenge);
        System.out.println("Kapazitaet: " + kapazitaet);
        System.out.println("Ablauf Datum: " + inhalt.ablaufdatum);
        System.out.println("Preis: " + preis + " Euro");
        System.out.println("-----------------");
    }
}
