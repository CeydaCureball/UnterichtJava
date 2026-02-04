package U003_5_Methodensignatur;

import java.util.Scanner;

public class ScannerUndMethoden {

    // Inputs:  Pizzagröße  -> "Klein"/"Mittel"/"Groß": String
    //          Belag       -> "Salami", "Pilze", "Extra Käse": String
    //          Anzahl      -> Ganzzahl: int
    // Output:  Bestellübersicht, Rechnung -> String

    static String pizzaGroesseBestimmen(int choice){
        String pizzaSizeString="";
        if(choice > 3 || choice < 1){
            System.out.println("Bitte wähle eine zulässige Größe!");
        }
        // else if () -> für jeden Fall dann -> wenn 1 dann speichere "klein" eine Variable usw.
        else if(choice == 1){
            pizzaSizeString = "Klein";
            System.out.println("Du hast eine kleine Pizza gewählt");
        } else if(choice == 2){
            pizzaSizeString = "Mittel";
            System.out.println("Du hast eine mittlere Pizza gewählt");
        }
        else if(choice == 3){
            pizzaSizeString = "Groß";
            System.out.println("Du hast eine große Pizza gewählt");
        }

        return pizzaSizeString;
    }

    static String pizzaBelagBestimmen(int choice){
        String toppingString="";

        if(choice > 3 || choice < 1){
            System.out.println("Bitte wähle eine gültige Zutat aus!");
        }else if(choice == 1){
            toppingString = "Salami";
            System.out.println("Du hast Salami gewählt");
        } else if(choice == 2){
            toppingString = "Pilze";
            System.out.println("Du hast Pilze gewählt");
        }
        else if(choice == 3){
            toppingString = "Extra Käse";
            System.out.println("Du hast Extra Käse gewählt");
        }

        return toppingString;
    }

    public static void main(String[] args) {
        // Begrüßung
        System.out.println("====== Herzlich Willkomen bei Marios Pizzeria ======");

        Scanner scan = new Scanner(System.in);
        int menuNavigation;
        System.out.println("Wähle die Größe deiner Pizza: (1) Klein, (2) Mittel, (3) Groß");

        menuNavigation = scan.nextInt(); // Rückgabetyp -> String
        pizzaGroesseBestimmen(menuNavigation);

        System.out.println(pizzaGroesseBestimmen(menuNavigation));
        System.out.println("Welchen Belag möchtest du? (1) Salami, (2) Pilze, (3) Extra Käse");
        menuNavigation = scan.nextInt(); // Rückgabetyp -> String
        pizzaBelagBestimmen(menuNavigation);


        // Under Construction!!!
        menuNavigation = scan.nextInt(); // Rückgabetyp -> String
//        pizzaAnzahlBestimmen(menuNavigation);
//        menuNavigation = scan.nextInt(); // Rückgabetyp -> String
//        bestellUebersichtAnzeigen();
        menuNavigation = scan.nextInt();
        String toppingString;

        // 5-6,
        // Lan Party 15
        // 25
//        System.out.println("Wie viele Pizzen möchtest du? ");
//        menuNavigation = scan.nextInt();
//        int numberOfPizzasInt;
//
//        if(menuNavigation < 1){
//            System.out.println("Bitte wähle eine gültige Anzahl aus!");
//        }
//        if(menuNavigation > 10){
//            System.out.println("Bist du dir sicher, dass du " + menuNavigation + " Pizzen bestellen möchtest? (1)Ja  (0)Nein");
//            int confirmation = scan.nextInt();
//            if(confirmation == 0){
//                System.out.println("Bestellvorgang abbrechen...");
//                System.out.println("Bitte starte den Bestellvorgang erneut");
//            }
//        }else {
//            numberOfPizzasInt = menuNavigation;
//            System.out.println("Du hast " + numberOfPizzasInt + " Pizzen gewählt");
//        }

    }


    // Schreibt selbst Methoden, um 2 ints zu subtrahieren (Minusrechnen) und zu multiplizieren
    static int addTwoNumbers(int numberOne, int numberTwo) {
        int result = numberOne + numberTwo;

        return numberOne;
    }




}
