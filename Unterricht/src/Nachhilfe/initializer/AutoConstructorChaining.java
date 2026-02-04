package Nachhilfe.initializer;

import java.util.ArrayList;

/**
 * Diese Klasse zeigt dieselbe Initialisierung
 * aber ausschließlich über Constructor-Chaining.
 *
 * Keine Initializer-Blöcke!
 */
public class AutoConstructorChaining {

    private String model;
    private int ps;
    private ArrayList<String> liste;

    public static int createdCarsCount;

    // =====================================================
    // Basiskonstruktor übernimmt alle gemeinsamen Aufgaben
    // =====================================================
    public AutoConstructorChaining() {
        System.out.println("Basiskonstruktor: Objekt wird vorbereitet");
        createdCarsCount++;
        liste = new ArrayList<>();
    }

    public AutoConstructorChaining(String model) {
        this(); // ruft Basiskonstruktor auf
        System.out.println("Konstruktor: Model gesetzt");
        this.model = model;
    }

    public AutoConstructorChaining(String model, int ps) {
        this(model); // ruft vorherigen Konstruktor auf
        System.out.println("Konstruktor: PS gesetzt");
        this.ps = ps;
    }

    // =====================================================
    // TESTMAIN
    // =====================================================
    public static void main(String[] args) {

        System.out.println("Programmstart\n");

        AutoConstructorChaining a1 = new AutoConstructorChaining();
        System.out.println();

        AutoConstructorChaining a2 = new AutoConstructorChaining("BMW");
        System.out.println();

        AutoConstructorChaining a3 = new AutoConstructorChaining("Audi", 200);
        System.out.println();

        System.out.println("Erstellte Autos: " + createdCarsCount);
    }
}
