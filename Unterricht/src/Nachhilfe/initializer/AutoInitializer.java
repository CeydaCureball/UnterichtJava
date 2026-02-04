package Nachhilfe.initializer;

import java.util.ArrayList;

/**
 * Diese Klasse demonstriert:
 *
 * - Static Initializer Block
 * - Instanz Initializer Block
 * - Konstruktoren OHNE Constructor-Chaining
 *
 * Ziel: Reihenfolge der Ausführung verstehen.
 */
public class AutoInitializer {

    private String model;
    private int ps;
    private ArrayList<String> liste;

    public static int createdCarsCount;

    // =====================================================
    // 1) STATIC INITIALIZER
    // =====================================================
    // Wird EINMAL ausgeführt, wenn die Klasse geladen wird.
    static {
        System.out.println("Static Initializer: Klasse wird geladen");
        createdCarsCount = 0;
    }

    // =====================================================
    // 2) INSTANZ INITIALIZER
    // =====================================================
    // Wird bei JEDEM Objekt ausgeführt – VOR dem Konstruktor.
    {
        System.out.println("Instanz Initializer: Objekt wird vorbereitet");
        createdCarsCount++;
        liste = new ArrayList<>();
    }

    // =====================================================
    // 3) KONSTRUKTOREN (kein this()-Chaining!)
    // =====================================================

    public AutoInitializer() {
        System.out.println("Konstruktor: Auto ohne Angaben erstellt");
    }

    public AutoInitializer(String model) {
        System.out.println("Konstruktor: Auto mit Model erstellt");
        this.model = model;
    }

    public AutoInitializer(String model, int ps) {
        System.out.println("Konstruktor: Auto mit Model und PS erstellt");
        this.model = model;
        this.ps = ps;
    }

    // =====================================================
    // 4) TESTMAIN
    // =====================================================
    public static void main(String[] args) {

        System.out.println("Programmstart\n");

        AutoInitializer a1 = new AutoInitializer();
        System.out.println();

        AutoInitializer a2 = new AutoInitializer("BMW");
        System.out.println();

        AutoInitializer a3 = new AutoInitializer("Audi", 200);
        System.out.println();

        System.out.println("Erstellte Autos: " + createdCarsCount);
    }
}
