package FahrzeugProjekt;

public  class Fahrzeug {
    // Attribute
    protected String leistung;
    protected String farbe;
    protected String fahrzeugTyp;
    protected String kennzeichen;
    protected int maxSpeed;
    protected String bewegungsraum;
    protected int anzPlaetze;
    protected int anzRaeder;

    public Fahrzeug(String leistung, String farbe, String fahrzeugTyp, int maxSpeed) {
        this.leistung = leistung;
        this.farbe = farbe;
        this.fahrzeugTyp = fahrzeugTyp;
        this.maxSpeed = maxSpeed;
    }

    public Fahrzeug() {

    }

    public void zeigeInfos() {
        System.out.println("Fahrzeug-Typ: " + fahrzeugTyp + " | Farbe: " + farbe + " | Leistung: " + leistung);
    }

    // Methoden
    public void bremsen() {

    }

    public void hupen() {

    }

    public void steuerung() {

    }

    public void starten() {
        System.out.println("Fahrzeug startet...");
    }
}