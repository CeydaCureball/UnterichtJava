package U004_Snackautomat.Produkte;

import java.util.ArrayList;

public class Snickers
{
    private static String name = "Snickers";
    private float preis;
    private String ablaufdatum;

    public Snickers(String date, float preis)
    {
        this.ablaufdatum = date;
        this.preis = preis;
    }

    public void printInfo() {
        System.out.println("Produkt: " + name + " Preis: " + preis + " Ablaufdatum: " + ablaufdatum);
    }

    // TODO: Eine Methode schreiben, die eine List mit Produkt erstellt
    public ArrayList<Snickers> fillSlotWithProducts(int ammount, String ablaufdatum, float preis)
    {
        ArrayList<Snickers> produkte = new ArrayList<Snickers>();
        // Erzeuge mithilfe einer Schleife so viele Snickers, wie es der ammount Parameter vorgibt
        // In der Schleife sollen neue Objekte von Snickers erstellt werden und in der List gespeichert werden
        // gebe zum Schluss die gefüllte List zurück
        return null;
    }
}
