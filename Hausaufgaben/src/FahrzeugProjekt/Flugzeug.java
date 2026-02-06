package FahrzeugProjekt;

public class Flugzeug extends Fahrzeug {
    private int maximaleFlughoehe;

    public Flugzeug(String leistung, String farbe, int maxSpeed, int flughoehe) {
        super(leistung, farbe, "Flugzeug", maxSpeed);
        this.maximaleFlughoehe = flughoehe;
    }

    public void fliegen() { }
    public void abheben() { }
    public void landen() { }
}