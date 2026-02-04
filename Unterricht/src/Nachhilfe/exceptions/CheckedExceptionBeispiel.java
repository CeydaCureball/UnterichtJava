package Nachhilfe.exceptions;

import java.io.IOException;

/**
 * Diese Klasse zeigt das Grundprinzip von CHECKED Exceptions.
 *
 * Wenn eine Methode eine Checked Exception werfen kann,
 * gibt es ZWEI verpflichtende Möglichkeiten:
 *
 * 1) Exception selbst behandeln (try-catch)
 * 2) Exception weiterwerfen (throws)
 *
 * Ohne eine dieser beiden Varianten kompiliert das Programm NICHT.
 */
public class CheckedExceptionBeispiel {

    /**
     * Diese Methode simuliert einen externen Fehler.
     * IOException ist eine CHECKED Exception.
     *
     * -> Deshalb MUSS die Methode "throws IOException" angeben.
     */
    public static void connectToDatabase() throws IOException {

        // Wir simulieren bewusst einen Verbindungsfehler
        throw new IOException("Datenbank nicht erreichbar!");
    }

    public static void main(String[] args) {

        // =====================================================
        // VARIANTE 1: Exception selbst behandeln (try-catch)
        // =====================================================

        try {
            connectToDatabase();
            System.out.println("Verbindung erfolgreich!");
        } catch (IOException e) {
            // Hier wird die Exception abgefangen und behandelt
            System.out.println("Fehler beim Verbinden:");
            System.out.println(e.getMessage());
        }

        // =====================================================
        // VARIANTE 2: Exception weiterwerfen (throws)
        // =====================================================
        // Diese Variante sieht man normalerweise so:
        //
        // public static void main(String[] args) throws IOException {
        //     connectToDatabase();
        // }
        //
        // -> Die main-Methode behandelt den Fehler NICHT selbst,
        //    sondern gibt die Verantwortung an den Aufrufer weiter.
        //
        // -> Bei main bedeutet das: Das Programm würde im Fehlerfall abstürzen.
        //
        // HINWEIS:
        // In diesem Beispiel ist Variante 2 nur erklärt,
        // weil main sonst doppelt existieren müsste.
        // =====================================================

        System.out.println("Programmende erreicht.");
    }
}
