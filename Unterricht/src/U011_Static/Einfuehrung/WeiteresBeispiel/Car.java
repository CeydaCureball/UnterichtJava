package U011_Static.Einfuehrung.WeiteresBeispiel;

public class Car {

    /**
     * Instanzvariablen / Objektvariablen:
     * Gehört einem OBJEKT (Car)
     * Jedes Objekt hat seine eigene Kopie der Variablen.
     */
    String model;
    int speed;

    /**
     * Eine statische Variable / Klassenvariable:
     * Gehört der KLASSE, nicht einem Objekt!
     * Es gibt sie nur EINMAL im Programm.
     */
    static int carCounter;



    /**
     * Instanz-Methode:
     * Kann nur aufgerufen werden, WENN ein Objekt existiert.
     * Sie greift auf die individuellen Daten des Autos zu.
     */
    void printInfo() {
        System.out.println("Modell: " + model);
        System.out.println("Speed: " + speed + " km/h");
    }

    /**
     * Statische Methode:
     * Kann OHNE Objekt aufgerufen werden.
     * Sie kann nur auf Klassenvariablen (static) zugreifen, nicht auf Instanzvariablen
     */
    static void printCarCount() {
        System.out.println("Bisher erstellte Autos: " + carCounter);
    }
}
