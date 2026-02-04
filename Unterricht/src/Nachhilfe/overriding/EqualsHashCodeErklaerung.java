package Nachhilfe.overriding;

import java.util.HashSet;
import java.util.Objects;

/**
 * Diese Klasse demonstriert:
 *
 * - Standardverhalten von equals() in Java
 * - Warum equals() überschrieben werden sollte
 * - Warum hashCode() immer gemeinsam mit equals() überschrieben wird
 */
public class EqualsHashCodeErklaerung {

    // Beispielklasse: Auto
    static class Auto {

        private String model;
        private int ps;

        public Auto(String model, int ps) {
            this.model = model;
            this.ps = ps;
        }

        // =====================================================
        // 1) equals() überschreiben
        // =====================================================
        @Override
        public boolean equals(Object obj) {

            // Prüfen: gleiche Referenz?
            if (this == obj) return true;

            // Prüfen: null oder anderer Typ?
            if (obj == null || getClass() != obj.getClass()) return false;

            // Typumwandlung
            Auto other = (Auto) obj;

            // Vergleich der relevanten Attribute
            return ps == other.ps && model.equals(other.model);
        }

        // =====================================================
        // 2) hashCode() überschreiben
        // =====================================================
        @Override
        public int hashCode() {
            // Erzeugt einen konsistenten Hash-Code aus den Attributen
            return Objects.hash(model, ps);
        }
    }

    // =====================================================
    // 3) TESTMAIN
    // =====================================================
    public static void main(String[] args) {

        Auto a1 = new Auto("BMW", 150);
        Auto a2 = new Auto("BMW", 150);

        // -----------------------------------------------------
        // Vergleich mit equals()
        // -----------------------------------------------------
        System.out.println("a1.equals(a2): " + a1.equals(a2));
        // → true, weil wir equals() überschrieben haben

        // -----------------------------------------------------
        // Vergleich mit ==
        // -----------------------------------------------------
        System.out.println("a1 == a2: " + (a1 == a2));
        // → false, weil es zwei verschiedene Objekte sind

        // -----------------------------------------------------
        // Verhalten in HashSet
        // -----------------------------------------------------
        HashSet<Auto> autos = new HashSet<>();
        autos.add(a1);
        autos.add(a2);

        System.out.println("Anzahl Autos im HashSet: " + autos.size());
        // → 1, weil equals() und hashCode() korrekt überschrieben sind
    }
}
