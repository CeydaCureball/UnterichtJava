package Hausaufgabe_20260113;


public class ProfileApp {

    public static void analyseUser() {
        String username = null;

        System.out.println("Analysiere User-Daten...");

        try {
            if (username.equals("Admin")) {
                System.out.println("Zugriff gewährt.");
            }
        } catch (NullPointerException e) {
            System.out.println("Fehler: Username ist null.");
        }
    }
}


