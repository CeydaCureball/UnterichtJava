package FahrzeugProjekt;

public class Main {
    public static void main(String[] args) {
        Motorrad harley = new Motorrad("75 PS", "Schwarz", 180, false);

        harley.hupen();         // Methode aus der Klasse Fahrzeug, die hier überschrieben wurde (Method Overriding)
        harley.bremsen();       // Von der Klasse Fahrzeug geerbte Methode (Inheritance)
        harley.wheelieMachen(); // Spezifische Methode, die nur in der Klasse Motorrad existiert


        /*
        Fahrzeug[] fahrzeuge = new Fahrzeug[10];

        fahrzeuge[0] = new Auto("150 PS", "Rot", 220);
        fahrzeuge[1] = new Motorrad("80 PS", "Schwarz", 200, false);
        fahrzeuge[2] = new Flugzeug("5000 PS", "Weiß", 900, 10000);



        for (Fahrzeug f : fahrzeuge) {
            if (f != null) {
                f.zeigeInfos();
                System.out.println("-------------------------");
            }
        }*/
    }

}
