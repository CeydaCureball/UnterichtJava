package FahrzeugProjekt;

public class Auto extends Fahrzeug {


   public Auto(){
       super();

   }

    public void fahren() { System.out.println("Das Auto fährt auf der Straße."); }
    public void parken() { System.out.println("Das Auto steht im Parkhaus."); }

    @Override
    public void starten() {
        System.out.println("Auto startet...");
    }

    public void tanken() {
        System.out.println("Auto wird betankt.");
    }
}