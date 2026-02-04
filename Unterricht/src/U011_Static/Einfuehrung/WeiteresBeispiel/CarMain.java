package U011_Static.Einfuehrung.WeiteresBeispiel;

public class CarMain {

    public static void main(String[] args) {

        System.out.println("=== Einführung: static am Beispiel Car ===");

        // Auf statische Variable zugreifen OHNE ein Objekt zu erstellen
        System.out.println("Aktuelle Anzahl Autos (carCounter): " + Car.carCounter);

        // Erstes Auto erstellen
        Car car1 = new Car();
        car1.model = "BMW";
        car1.speed = 180;

        // carCounter erhöhen, weil ein Auto erstellt wurde
        Car.carCounter++;

        // Zweites Auto erstellen
        Car car2 = new Car();
        car2.model = "Audi";
        car2.speed = 200;

        Car.carCounter++;

        // Ausgabe der Objektdaten
        System.out.println("\n--- Auto 1 ---");
        System.out.println("Modell: " + car1.model);
        System.out.println("Speed:  " + car1.speed);

        System.out.println("\n--- Auto 2 ---");
        System.out.println("Modell: " + car2.model);
        System.out.println("Speed:  " + car2.speed);

        // Ausgabe der statischen Variable
        System.out.println("\n=== Statische Variable ===");
        System.out.println("Anzahl erstellter Autos (carCounter): " + Car.carCounter);

        // Noch einmal Zugriff über ein Objekt (nicht empfohlen, aber erlaubt)
        car1.carCounter++;
        System.out.println("carCounter nach Erhöhung über car1: " + Car.carCounter);

        /*
         * WICHTIGE ERKENNTNIS:
         *
         * car1.model und car2.model sind unterschiedlich → gehört dem Objekt
         * car1.speed und car2.speed sind unterschiedlich → gehört dem Objekt
         *
         * Car.carCounter ist bei ALLEN gleich → gehört der KLASSE
         */
    }
}
