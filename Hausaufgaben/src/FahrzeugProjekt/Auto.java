package FahrzeugProjekt;

public class Auto extends Fahrzeug {
    public Auto(String leistung, String farbe, int maxSpeed) {
        super(leistung, farbe, "Auto", maxSpeed);
    }

    public void fahren() { System.out.println("Das Auto fährt auf der Straße."); }
    public void parken() { System.out.println("Das Auto steht im Parkhaus."); }
}