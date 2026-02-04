package Nachhilfe.variablentypen;

/**
 * Diese Klasse erklärt:
 *
 * 1) Instanzvariablen
 * 2) Statische Variablen
 * 3) Lokale Variablen
 *
 * Zusätzlich:
 * -> Default-Werte von Variablen
 */
public class VariablenTypenErklaerung {

    // =====================================================
    // 1) INSTANZVARIABLEN
    // =====================================================
    // Erhalten AUTOMATISCH Default-Werte, wenn kein Wert gesetzt wird
    private String name;   // Default: null
    private int ps;        // Default: 0

    // =====================================================
    // 2) STATISCHE VARIABLEN (KLASSENVARIABLEN)
    // =====================================================
    // Ebenfalls automatische Default-Werte
    private static int anzahlObjekte;   // Default: 0
    private static double version;      // Default: 0.0

    // =====================================================
    // KONSTRUKTOR
    // =====================================================
    public VariablenTypenErklaerung() {
        // Kein explizites Setzen der Variablen nötig
        // -> Default-Werte bleiben bestehen
        anzahlObjekte++;
    }

    public VariablenTypenErklaerung(String name, int ps) {
        this.name = name;  // überschreibt Default null
        this.ps = ps;      // überschreibt Default 0
        anzahlObjekte++;
    }

    // =====================================================
    // 3) METHODE MIT LOKALEN VARIABLEN
    // =====================================================
    public void anzeigen() {

        // Lokale Variablen erhalten KEINE Default-Werte!
        // Sie müssen vor der Benutzung initialisiert werden.
        int temp = ps * 2;

        System.out.println("Name: " + name);
        System.out.println("PS: " + ps);
        System.out.println("Temp: " + temp);
        System.out.println("Objekte gesamt: " + anzahlObjekte);
        System.out.println("Version: " + version);
    }

    // =====================================================
    // TESTMAIN
    // =====================================================
    public static void main(String[] args) {

        System.out.println("Erstes Objekt (Default-Konstruktor)");
        VariablenTypenErklaerung v1 = new VariablenTypenErklaerung();
        v1.anzeigen();

        System.out.println("\nZweites Objekt (Werte gesetzt)");
        VariablenTypenErklaerung v2 = new VariablenTypenErklaerung("Audi", 200);
        v2.anzeigen();
    }
}
