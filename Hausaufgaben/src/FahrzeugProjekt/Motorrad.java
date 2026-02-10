package FahrzeugProjekt;

public class Motorrad extends Fahrzeug {


    private boolean hatBeiwagen;

    public Motorrad(String leistung, String farbe, int maxSpeed, boolean hatBeiwagen) {
        // (Fahrzeug) constructor' aufrufen
        super(leistung, farbe, "Motorrad", maxSpeed);
        this.hatBeiwagen = hatBeiwagen;
    }

    @Override
    public void zeigeInfos() {
        super.zeigeInfos();
        System.out.println("-> Spezifisch: Hat Beiwagen: " + hatBeiwagen);
    }
    public void wheelieMachen() {
    }

    @Override
    public void hupen() {
        System.out.println("Das Motorrad hupt: Miiep Miiep!");
    }
}