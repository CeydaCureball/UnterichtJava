package Nachhilfe.kapselung;

/**
 * Testklasse für das Bankkonto.
 *
 * Zeigt:
 * → Nutzung der PUBLIC Methoden
 * → Kein direkter Zugriff auf private Daten möglich
 */
public class BankApp {

    public static void main(String[] args) {

        // Neues Bankkonto erstellen
        BankAccount account1 = new BankAccount();

        // -------------------------------------------------
        // Kontostand lesen (nur über Getter möglich)
        // -------------------------------------------------
        System.out.println(account1.getBalance());

        // -------------------------------------------------
        // Ungültige Einzahlung testen (negativer Betrag)
        // → Wird durch Kapselung verhindert
        // -------------------------------------------------
        account1.deposit(-100);

        // -------------------------------------------------
        // Zu große Abhebung testen
        // → Wird ebenfalls verhindert
        // -------------------------------------------------
        account1.withdraw(10000);
    }
}
