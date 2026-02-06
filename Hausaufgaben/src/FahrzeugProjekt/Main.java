package FahrzeugProjekt;

public class Main {
    public static void main(String[] args) {
        Motorrad harley = new Motorrad("75 PS", "Schwarz", 180, false);

        harley.hupen();         // Methode aus der Klasse Fahrzeug, die hier überschrieben wurde (Method Overriding)
        harley.bremsen();       // Von der Klasse Fahrzeug geerbte Methode (Inheritance)
        harley.wheelieMachen(); // Spezifische Methode, die nur in der Klasse Motorrad existiert
    }
}
