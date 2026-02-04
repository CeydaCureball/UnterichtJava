package Nachhilfe.exceptions;
import java.util.Scanner;

/**
 * Diese Klasse demonstriert das Prinzip von UNCHECKED Exceptions
 * am Beispiel eines Login-Systems.
 *
 * IllegalArgumentException ist eine Unchecked Exception.
 *
 * -> Keine "throws"-Pflicht
 * -> try-catch ist OPTIONAL
 * -> Compiler erzwingt keine Behandlung
 */
public class UncheckedExceptionBeispiel {

    // Korrekte Zugangsdaten
    private static final String CORRECT_USER = "admin";
    private static final String CORRECT_PASS = "1234";

    /**
     * Prüft Benutzername und Passwort.
     * Bei falschen Daten wird eine Unchecked Exception geworfen.
     */
    public static void login(String username, String password) {

        // Falls die Daten falsch sind → Exception
        if (!username.equals(CORRECT_USER) || !password.equals(CORRECT_PASS)) {
            throw new IllegalArgumentException(
                    "Login fehlgeschlagen: Benutzername oder Passwort falsch."
            );
        }

        System.out.println("Login erfolgreich! Willkommen " + username);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Benutzername: ");
        String user = sc.nextLine();

        System.out.print("Passwort: ");
        String pass = sc.nextLine();

        // =====================================================
        // VARIANTE 1: Keine Behandlung (Programmabbruch möglich)
        // =====================================================
        // login(user, pass);
        //
        // -> Bei falschen Daten würde das Programm abstürzen
        // -> Exception wird nicht abgefangen
        // =====================================================


        // =====================================================
        // VARIANTE 2: Freiwillige Behandlung mit try-catch
        // =====================================================

        try {
            login(user, pass);
            System.out.println("Zugriff erlaubt.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Bitte erneut versuchen.");
        }

        // =====================================================
        // Compiler verlangt KEIN try-catch und KEIN throws.
        // Behandlung ist freiwillig!
        // =====================================================

        System.out.println("Programm beendet.");
        sc.close();
    }
}
