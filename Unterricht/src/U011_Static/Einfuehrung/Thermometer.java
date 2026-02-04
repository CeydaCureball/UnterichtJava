package U011_Static.Einfuehrung;

// Klasse mit nicht-statischen Eigenschaften
public class Thermometer {
    // public | private | static | (protected) - kommt zu einem späteren Zeitpunkt


    // Klassenebene

    // static - wir brauchen kein Objekt, sondern man greift direkt über die Klasse darauf zu
    public static boolean misstDieTemperatur = true;
    public static int termometherCounter;

    // Konstruktor - wird aufgerufen, wenn ein Objekt der Klasse erstellt wird
    public Thermometer(double celsius)
    {
        // this bezieht sich auf das erstellte Objekt
        this.privateCelsius = celsius;

        // jedes Mal, wenn ein Objekt erstellt wird, soll der Counter um 1 erhöht werden
        termometherCounter++;
    }

    // Instanzebene

    // public ist ein öffentlicher Zugriff - andere Klassen können auf diese Attribute/Methoden ohne Probleme zugreifen
    // es nur über das Objekt von einer Klasse sichtbar!
    public double celsius;

    // private ist nur für die Klasse selbst sichtbar
    // es kann auch nur über ein Objekt "zugegriffen" werden
    private double privateCelsius;

    // Setter Methode für die private Variable privateCelsius, um sie zu verändern
    // wir scheriben void, weil wir keinen Rückgabewert haben
    public void SetPrivateCelsius(double value)
    {
        // wir können zusätzlihc prüfen, ob der value in einem bestimmten Wertebereich ist
        if (value >= -273.1)
        {
            privateCelsius = value;
            System.out.println("privateCelsius wurde geändert auf: " + privateCelsius);
        } else System.out.println("Wurde nicht geändert, ist kleiner als -273.1 Grad!");
    }

    // Wir definieren einen Getter, welcher das private Attribut zurückgibt
    public double GetPrivateCelsius()
    {
        return privateCelsius;
    }
}

