package Nachhilfe.increment_decrement;

/**
 * Diese Klasse erklärt die wichtigsten Eigenheiten von
 * Prä- und Post-Inkrement sowie typische Prüfungsfallen.
 *
 */
public class Erklaerung {

    public static void main(String[] args) {

        // =====================================================
        // 1) GRUNDREGELN
        // =====================================================
        // Prä-Inkrement:  ++x  → erst erhöhen, dann verwenden
        // Post-Inkrement: x++  → erst verwenden, dann erhöhen


        // =====================================================
        // 2) EINFACHE BEISPIELE
        // =====================================================

        int a = 5;
        System.out.println(++a); // 6
        System.out.println(a);   // 6

        int b = 5;
        System.out.println(b++); // 5
        System.out.println(b);   // 6


        // =====================================================
        // 3) KLASSISCHE PRÜFUNGSFALLE: i = i++
        // =====================================================

        int i = 5;
        i = i++;

        // i++ liefert 5 → i wird intern 6 → danach wird 5 zurückgeschrieben
        // Endwert bleibt 5
        System.out.println(i); // 5


        // =====================================================
        // 4) ZUM VERGLEICH: i = ++i
        // =====================================================

        int j = 5;
        j = ++j;

        // ++j erhöht zuerst auf 6 → 6 wird zugewiesen
        System.out.println(j); // 6


        // =====================================================
        // 5) ZUWEISUNG MIT SEITENEFFEKTEN
        // =====================================================

        int m = 2;
        m = ++m + m++;
        // ++m → m=3, Wert 3
        // m++ → Wert 3, danach m=4
        // m = 3 + 3 = 6
        System.out.println(m); // 6


        // =====================================================
        // 6) PRÄ/POST IN BEDINGUNGEN
        // =====================================================

        int p = 4;
        int q = 5;

        if (p++ > ++q) {
            System.out.println("if-Zweig");
        } else {
            System.out.println("else-Zweig");
        }

        // p++ → Vergleichswert 4, danach p = 5
        // ++q → q = 6
        // 4 > 6 → false → else-Zweig


        // =====================================================
        // 7) PRÄ + POST IM GLEICHEN AUSDRUCK (höchste Schwierigkeit)
        // =====================================================

        int x = 3;

        // x++ → liefert 3, danach x = 4
        // ++x → x wird erst zu 5, dann Wert 5
        System.out.println(x++ + ++x); // 3 + 5 = 8
        System.out.println(x);         // Endwert: 5
    }
}
