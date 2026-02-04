package Hausaufgabe_20260202;

import java.util.Scanner;

public class KinoSystem {

    static void main() {
        Kino kino = new Kino("CeyssKino");
        Scanner scanner = new Scanner(System.in);

        kino.addSaal(new Kinosaal("Saal 1 " , 5,5));
        kino.addSaal(new Kinosaal("Saal 2 " , 5,8));
        kino.addSaal(new Kinosaal("Saal 3 " , 10,5));

        boolean weiter = true;

        while (weiter) {
            System.out.println("🌸🌸🌸 Ceyss`Kino Reservierungssystem 🌸🌸🌸");

            kino.zeigeAlleSaale();

            System.out.print("In welchem Saal möchten Sie reservieren? (Name eingeben, 'exit' zum Beenden): ");
            String saalname =  scanner.nextLine().trim();


            if(saalname.equals("exit")) {
                weiter = false;
                break;
            }

            try {

                System.out.print("Reihe  eingeben: ");
                int reihe = scanner.nextInt();

                System.out.print("Spalte  eingeben: ");
                int spalte = scanner.nextInt();

                scanner.nextLine();

                kino.reserviereSitz(saalname,reihe,spalte);

            } catch (java.util.InputMismatchException e) {
                System.out.println("Ungültige Eingabe! Bitte Zahlen eingeben.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Ein Fehler ist aufgetreten: " + e.getMessage());
            }

            System.out.println();
            System.out.println("Aktuelle Belegung:");
            for (Kinosaal saal : kino.getSaele()) {
               if (saal.getName().trim().equalsIgnoreCase(saalname))
                    saal.zeigeBelegung();
            }

        }
        scanner.close();
    }

}
