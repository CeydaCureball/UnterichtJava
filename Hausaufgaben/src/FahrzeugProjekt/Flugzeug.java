package FahrzeugProjekt;

public class Flugzeug extends Fahrzeug {
    private int maximaleFlughoehe;

    public Flugzeug(){
        super();
    }
    public Flugzeug(String leistung, String farbe, int maxSpeed, int flughoehe) {
        super(leistung, farbe, "Flugzeug", maxSpeed);
        this.maximaleFlughoehe = flughoehe;
    }

    public void fliegen() { }
    public void abheben() { }
    public void landen() { }
    @Override
    public void starten() {
        System.out.println("Flugzeug startet...");
    }

    public void flughöheAnpassen() {
        System.out.println("Flughöhe wird angepasst.");
    }
}