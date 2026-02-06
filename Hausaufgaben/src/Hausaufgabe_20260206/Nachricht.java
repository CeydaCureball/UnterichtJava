package Hausaufgabe_20260206;

public class Nachricht {
    protected String text;


    public Nachricht(String text) {
        this.text = text;
    }

    public void senden() {
        System.out.println("Nachricht: " + text + " wurde gesendet.");
    }
}