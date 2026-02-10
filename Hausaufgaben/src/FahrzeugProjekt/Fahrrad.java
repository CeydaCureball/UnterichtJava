package FahrzeugProjekt;

public class Fahrrad extends Fahrzeug {

    public Fahrrad() {
        super();
    }
    public Fahrrad(String farbe, int maxSpeed) {
        super("Muskelkraft", farbe, "Fahrrad", maxSpeed);
    }

    public void inDiePedaleTreten() {

    }
    @Override
    public void starten() {
        System.out.println("Fahrrad startet...");
    }

    public void ketteÖlen() {
        System.out.println("Kette wird geölt.");
    }
}