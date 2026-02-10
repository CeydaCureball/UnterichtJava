package FahrzeugProjekt;

public class Boot extends Fahrzeug {
    private String ruder;
    private double tiefgang;
    private double verdraengung;

    public Boot(){
        super();
    }
    public Boot(String leistung, String farbe, int maxSpeed, double tiefgang) {
        super(leistung, farbe, "Boot", maxSpeed);
        this.tiefgang = tiefgang;
    }

    public void ankern() {  }
    public void ablegen() {  }
    public void anlegen() {  }

    @Override
    public void starten() {
        System.out.println("Boot startet...");
    }

    public void tanken() {
        System.out.println("Boot wird betankt.");
    }
}