package Hausaufgabe_20251126;

import java.util.Scanner;

public class SwitchCase {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        getMonat();
        taschenRechner();
        getWochentag();
        tuerSchlossCheck();

        scanner.close();
    }


    public static void getMonat(){

        System.out.print("Bitte geben Sie eine Monatszahl (1-12) ein: ");
        int monat = scanner.nextInt();

        switch(monat) {
            case 1: System.out.println("Januar"); break;
            case 2: System.out.println("Februar"); break;
            case 3: System.out.println("März"); break;
            case 4: System.out.println("April"); break;
            case 5: System.out.println("Mai"); break;
            case 6: System.out.println("Juni"); break;
            case 7: System.out.println("Juli"); break;
            case 8: System.out.println("August"); break;
            case 9: System.out.println("September"); break;
            case 10: System.out.println("Oktober"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("Dezember"); break;
            default: System.out.println("Fehler: Ungültiger Monat!"); break;
        }
    }

    public static void taschenRechner(){
        System.out.println("--- Taschenrechner ---");
        System.out.print("Erste Zahl: ");
        double zahl1 = scanner.nextDouble();

        System.out.print("Operator (+, -, *, /): ");
        String operator = scanner.next();

        System.out.print("Zweite Zahl: ");
        double zahl2 = scanner.nextDouble();

        double ergebnis = 0;

        switch (operator) {
            case "+": ergebnis = zahl1 + zahl2; break;
            case "-": ergebnis = zahl1 - zahl2; break;
            case "*": ergebnis = zahl1 * zahl2; break;
            case "/":

                if (zahl2 != 0) {
                    ergebnis = zahl1 / zahl2;
                } else {
                    System.out.println("Fehler: Teilen durch Null nicht möglich!");
                    return;
                }
                break;
            default:
                System.out.println("Fehler: Ungültiger Operator!");
                return;
        }

        System.out.println("Ergebnis: " + ergebnis);
    }

    public static void getWochentag(){
        System.out.print("Bitte geben Sie eine Wochentagszahl (1-7) ein: ");
        int tag = scanner.nextInt();

        switch(tag) {
            case 1: System.out.println("Montag"); break;
            case 2: System.out.println("Dienstag"); break;
            case 3: System.out.println("Mittwoch"); break;
            case 4: System.out.println("Donnerstag"); break;
            case 5: System.out.println("Freitag"); break;
            case 6: System.out.println("Samstag"); break;
            case 7: System.out.println("Sonntag"); break;
            default: System.out.println("Fehler: Ungültiger Tag!"); break;
        }
    }

    public static void tuerSchlossCheck(){
        System.out.println("--- Sicherheits-System ---");
        System.out.print("Bitte geben Sie Ihren Zugangscode ein: ");
        int code = scanner.nextInt();
        switch(code) {
            case 8524:
                System.out.println("Code akzeptiert: Administrator.");
                System.out.println("Zugriff: ALLE TÜREN GEÖFFNET");
                break;
            case 5243:
                System.out.println("Code akzeptiert: Mitarbeiter");
                System.out.println("Zugriff: Büro und Personalküche");
                break;
            case 2595:
                System.out.println("Code akzeptiert: Gast.");
                System.out.println("Zugriff: Nur Warteraum");
                break;

            default:
                System.out.println("ZUGRIFF VERWEIGERT!");
                break;
        }

    }
}
