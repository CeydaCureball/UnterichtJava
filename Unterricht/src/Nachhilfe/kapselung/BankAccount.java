package Nachhilfe.kapselung;

/**
 * Diese Klasse stellt ein einfaches Bankkonto dar.
 *
 * Zentrales Lernziel:
 * → KAPSELUNG
 *
 * Der Kontostand ist PRIVATE und kann
 * nur über kontrollierte Methoden verändert werden.
 */
public class BankAccount {

    /**
     * Der aktuelle Kontostand.
     *
     * private:
     * → Von außen NICHT direkt zugreifbar
     * → Schutz vor ungültigen Änderungen
     */
    private double balance;

    /**
     * Standardkonstruktor.
     * Startwert des Kontos ist automatisch 0.0
     */
    public BankAccount() { }

    /**
     * Getter zum LESEN des Kontostands.
     *
     * Wichtig:
     * → Nur Lesen erlaubt, KEIN direktes Setzen.
     */
    public double getBalance() {
        return balance;
    }

    // =====================================================
    // PUBLIC FACHLICHE METHODEN
    // =====================================================

    /**
     * Geld einzahlen.
     *
     * Regeln:
     * → Betrag darf nicht negativ sein
     */
    public void deposit(double amount) {

        // Ungültige Werte verhindern
        if (isNegativeValue(amount)) {
            return;
        }

        // Kontostand erhöhen
        balance += amount;
    }

    /**
     * Geld abheben.
     *
     * Regeln:
     * → Betrag darf nicht negativ sein
     * → Konto muss gedeckt sein
     */
    public void withdraw(double amount) {

        // Negative Beträge verhindern
        if (isNegativeValue(amount)) {
            return;
        }

        // Prüfen, ob genug Geld vorhanden ist
        if (balance < amount) {
            System.out.println("Konto nicht ausreichend gedeckt!");
            return;
        }

        // Kontostand verringern
        balance -= amount;
    }

    // =====================================================
    // PRIVATE HILFSMETHODEN
    // =====================================================

    /**
     * Prüft, ob ein Betrag negativ ist.
     *
     * private:
     * → Nur innerhalb der Klasse nutzbar
     * → Versteckt interne Logik
     */
    private boolean isNegativeValue(double amount) {

        if (amount < 0) {
            System.out.println("Negative Werte nicht erlaubt");
            return true;
        }

        return false;
    }
}
