package Hausaufgabe_20251205;

public class Produkt {

    String name;
    double preis;
    int bestand;



    public Produkt(String name, double preis, int bestand) {
        this.name = name;
        this.preis = preis;
        this.bestand = bestand;
    }
    public void infoProdukt(){
        System.out.println("Name: " + name + " Preis: "  + preis + " Bestand: " + bestand);
    }
}
