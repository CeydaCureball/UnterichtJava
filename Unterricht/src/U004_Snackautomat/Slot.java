package U004_Snackautomat;

import U004_Snackautomat.Produkte.Snickers;

import java.util.ArrayList;

public class Slot
{
    // TODO: inhalt als ArrayList anlegen
    // Wichtig, damit wir nicht nur 1 Produkt bzw. 1 object speichern können, sondern direkt eine komplette List an objects speichern
    public ArrayList<Snickers> inhalt;

    public int kapazitaet;
    public int aktuelleMenge;
    public double preis;
    public int slotNummer;

    // TODO: im Konstruktor inh als ArrayList empfangen
    public Slot(int slotNummer, int kapa, int aktMenge, double pre, ArrayList<Snickers> inh)
    {
        this.slotNummer = slotNummer;
        this.kapazitaet = kapa;
        this.preis = pre;
        this.inhalt = inh;
        this.aktuelleMenge = aktMenge;
    }
}
