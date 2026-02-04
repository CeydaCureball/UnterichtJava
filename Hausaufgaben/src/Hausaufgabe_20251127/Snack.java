package Hausaufgabe_20251127;

public class Snack {

    String name;
    String ablaufdatum;
    String sorte;
    double gewicht;

    public Snack(String name, String ablaufdatum){
        this.name = name;
        this.ablaufdatum = ablaufdatum;

    }
    public Snack(String name, String ablaufdatum, String sorte, double gewicht) {
        this.name = name;
        this.ablaufdatum = ablaufdatum;
        this.sorte = sorte;
        this.gewicht = gewicht;
    }
}