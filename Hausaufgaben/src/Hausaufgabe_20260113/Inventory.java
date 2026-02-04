package Hausaufgabe_20260113;

public class Inventory {
    public static void chooseItem(){
        String[] items = {"Schwert", "Schild"};
        int choice = 5;

        System.out.println("Wähle Item 0, 1 oder 2:");
        try{
            System.out.println("Du wählst: " + items[choice]);
        } catch (ArrayIndexOutOfBoundsException  e){
            System.out.println("Fehler: Ungültige Item-Auswahl.");
        }
    }
}
