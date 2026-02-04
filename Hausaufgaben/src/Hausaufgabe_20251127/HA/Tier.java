package Hausaufgabe_20251127.HA;


public class Tier {

    String name;
    String tierart;
    int alter;

    public Tier(String name, String tierart, int alter) {
        this.name = name;
        this.tierart = tierart;
        this.alter = alter;
    }
    public static void main(String[] args) {

        Tier hund = new Tier("Bello", "Hund", 3);
        Tier katze = new Tier("Minka", "Katze", 5);
        Tier hamster = new Tier("Flitzi", "Hamster", 1);

        hund.infoAnzeigen();
        katze.infoAnzeigen();
        hamster.infoAnzeigen();
        /*Anstatt für jedes Tier (Hund, Katze, Hamster) eine eigene Klasse zu schreiben,
        habe ich eine allgemeine Klasse namens Tier definiert.*/

    }

    public void infoAnzeigen() {
        System.out.println("Name: " + this.name);
        System.out.println("Tierart: " + this.tierart);
        System.out.println("Alter: " + this.alter + " Jahre");
        System.out.println("---");
    }
}
