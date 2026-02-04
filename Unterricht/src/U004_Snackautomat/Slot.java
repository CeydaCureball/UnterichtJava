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

    public ArrayList<Snickers> getInhalt() {
        return inhalt;
    }

    public void setInhalt(ArrayList<Snickers> inhalt) {
        this.inhalt = inhalt;
    }

    public int getKapazitaet() {
        return kapazitaet;
    }

    public void setKapazitaet(int kapazitaet) {
        this.kapazitaet = kapazitaet;
    }

    public int getAktuelleMenge() {
        return aktuelleMenge;
    }

    public void setAktuelleMenge(int aktuelleMenge) {
        this.aktuelleMenge = aktuelleMenge;
    }

    public double getPreis() {
        return preis;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }

    public int getSlotNummer() {
        return slotNummer;
    }

    public void setSlotNummer(int slotNummer) {
        this.slotNummer = slotNummer;
    }
    public void printInfo() {
        System.out.println("---- SNICKERS INFO ----");
        System.out.println("Slot Nummer: " + slotNummer);
        System.out.println("Preis: " + preis + " €");
        System.out.println("------------------------");
    }

    @Override
    public String toString() {
        return "Slot{" +
                "inhalt=" + inhalt +
                ", kapazitaet=" + kapazitaet +
                ", aktuelleMenge=" + aktuelleMenge +
                ", preis=" + preis +
                ", slotNummer=" + slotNummer +
                '}';
    }
}
