package Hausaufgabe_20251201;


import java.io.IOException;
import java.util.Scanner;

public class Sparschwein {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        double gesamt = 0;
        String weiter;

        do {
            System.out.print("Geldbetrag eingeben: ");
            double betrag = scanner.nextDouble();
            gesamt += betrag;

            System.out.println("Aktuell Gesamtbetrag: " + gesamt + " €");

            System.out.print("Weiteren Betrag eingeben? (j/n): ");
            weiter = scanner.next();

        } while (weiter.equalsIgnoreCase("j"));

        System.out.println("Endsumme: " + gesamt + " €");
    }
}
