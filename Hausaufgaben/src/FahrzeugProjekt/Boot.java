package FahrzeugProjekt;

public class Boot extends Fahrzeug {
    private String ruder;
    private double tiefgang;
    private double verdraengung;

    public Boot(String leistung, String farbe, int maxSpeed, double tiefgang) {
        super(leistung, farbe, "Boot", maxSpeed);
        this.tiefgang = tiefgang;
    }

    public void ankern() {  }
    public void ablegen() {  }
    public void anlegen() {  }
}