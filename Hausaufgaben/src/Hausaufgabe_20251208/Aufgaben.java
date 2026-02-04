package Hausaufgabe_20251208;

import java.util.ArrayList;
import java.util.Scanner;

public class Aufgaben {

    private String kategorie;
    private String text;
    private String datum;
    private String zeit;
    private boolean istErledigt;

    public Aufgaben(String kategorie, String text, String datum, String zeit) {
        this.kategorie = kategorie;
        this.text = text;
        this.datum = datum;
        this.zeit = zeit;
        this.istErledigt = false;
    }
    public Aufgaben(String kategorie, String text, String datum, String zeit, boolean istErledigt) {
        this.kategorie = kategorie;
        this.text = text;
        this.datum = datum;
        this.zeit = zeit;
        this.istErledigt = false;
    }


    public String getText() {
        return text;
    }

    public String getDatum() {
        return datum;
    }

    public String getZeit() {
        return zeit;
    }


    public void erledigen() {
        this.istErledigt = true;
    }
    public String getkategorie() {
        return kategorie;
    }
    public String anzeigen() {
        return "Kategorie: " + kategorie + ", Text: " + text +
                ", Datum: " + datum + ", Zeit: " + zeit +
                ", Erledigt: " + (istErledigt ? "Ja" : "Nein");
    }
}
