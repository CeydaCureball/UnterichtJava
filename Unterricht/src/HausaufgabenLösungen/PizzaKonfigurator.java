package HausaufgabenLösungen;

import java.util.Scanner;

public class PizzaKonfigurator {

 //region Hier sind die Variablen
    static int menuNavigation;
    static int numberOfPizzasInt;
    static String pizzaSizeString;
    static String toppingString;
    static double totalPrice;
    static double sizePrice;
    static double toppingPrice;
//endregion
    static Scanner scan = new Scanner(System.in);


    public static void main(String[] args) {

        System.out.println("====== Herzlich Willkomen bei Marios Pizzeria ======");

        getPizzaSize();
        getTopping();
        getNumberOfPizzas();
        calculatePrice();
        showOrder();
    }

    static void getPizzaSize(){

        System.out.println("Wähle die Größe deiner Pizza: (1) Klein, (2) Mittel, (3) Groß");

        menuNavigation = scan.nextInt(); // Rückgabetyp -> String
        if(menuNavigation > 3 || menuNavigation < 1){
            System.out.println("Bitte wähle eine zulässige Größe!");
        }
        // else if () -> für jeden Fall dann -> wenn 1 dann speichere "klein" eine Variable usw.
        else if(menuNavigation == 1){
            pizzaSizeString = "Klein";
            sizePrice = 5;
            System.out.println("Du hast eine kleine Pizza gewählt");
        } else if(menuNavigation == 2){
            pizzaSizeString = "Mittel";
            sizePrice = 6;
            System.out.println("Du hast eine mittlere Pizza gewählt");
        }
        else if(menuNavigation == 3){
            pizzaSizeString = "Groß";
            sizePrice = 7;
            System.out.println("Du hast eine große Pizza gewählt");
        }
    }

    static void getTopping(){
        System.out.println("Welchen Belag möchtest du? (1) Salami, (2) Pilze, (3) Extra Käse");

        menuNavigation = scan.nextInt();

        if(menuNavigation > 3 || menuNavigation < 1){
            System.out.println("Bitte wähle eine gültige Zutat aus!");
        }else if(menuNavigation == 1){
            toppingString = "Salami";
            toppingPrice = 2.5;
            System.out.println("Du hast Salami gewählt");
        } else if(menuNavigation == 2){
            toppingString = "Pilze";
            toppingPrice = 1.8;
            System.out.println("Du hast Pilze gewählt");
        }
        else if(menuNavigation == 3){
            toppingString = "Extra Käse";
            toppingPrice = 1.5;
            System.out.println("Du hast Extra Käse gewählt");
        }
    }

    static void getNumberOfPizzas(){
        System.out.println("Wie viele Pizzen möchtest du? ");
        menuNavigation = scan.nextInt();


        if(menuNavigation < 1){
            System.out.println("Bitte wähle eine gültige Anzahl aus!");
        }
        if(menuNavigation > 10){
            System.out.println("Bist du dir sicher, dass du " + menuNavigation + " Pizzen bestellen möchtest? (1)Ja  (0)Nein");
            int confirmation = scan.nextInt();
            if(confirmation == 0){
                System.out.println("Bestellvorgang abbrechen...");
                System.out.println("Bitte starte den Bestellvorgang erneut");
            }
        }else {
            numberOfPizzasInt = menuNavigation;
            System.out.println("Du hast " + numberOfPizzasInt + " Pizzen gewählt");
        }
    }

    static void showOrder(){
        System.out.println("--------------------");
        System.out.println("Deine Bestellung:");
        System.out.println("Pizzagröße: " + pizzaSizeString);
        System.out.println("Pizzatopping: " + toppingString);
        System.out.println("Pizzaanzahl: " + numberOfPizzasInt);
        System.out.println("--------------------");
        System.out.println("Preis: " + totalPrice);
    }

    static void calculatePrice()
    {
        totalPrice = (sizePrice + toppingPrice) * numberOfPizzasInt;
    }
}
