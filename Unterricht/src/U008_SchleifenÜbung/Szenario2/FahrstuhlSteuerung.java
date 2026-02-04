package U008_SchleifenÜbung.Szenario2;

import java.util.Scanner;

public class FahrstuhlSteuerung {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Wie viele Stockwerke gibt es?");
        int highestFloor = getUserInputInt(scan);
        System.out.println("Was ist das niedrigste Stockwerk?");
        int lowestFloor = -getUserInputInt(scan); // mit Betrag rechnen
        Fahrstuhl elevator = new Fahrstuhl(lowestFloor, highestFloor, 0);
        boolean exitProgram = false;
        while(!exitProgram){
            System.out.println("Wähle dein Stockwerk: "+ lowestFloor +" bis "+ highestFloor);
            // Stockwerke flexibilisieren ausgehend von gültiger Stockwerke
            int targetFloor = getUserInputInt(scan);
            setTargetFloor(elevator, targetFloor);
            moveElevatorToTargetFloor(elevator);
            // erneut anfordern
            System.out.println("Willst du den Aufzug erneut anfordern? (0) Nein, (1) Ja");
            int choice = getUserInputInt(scan);
            if(choice == 0){
                exitProgram = true;
            }
        }
        System.out.println("Programm wird beendet...");


    }
    /**
     *  setzt den targetFloor neu beim entsprechenden Fahrstuhl
     */

    public static void setTargetFloor(Fahrstuhl lift, int targetFloor){

        lift.zielEtage = targetFloor;
    }

    /**
     * Bewegt Fahrstuhl Objekt zur zielEtage
     */
    public static void moveElevatorToTargetFloor(Fahrstuhl lift){

        // lift.aktuelleEtage -> lift.zielEtage;
        int start = lift.aktuelleEtage;
        int target = lift.zielEtage;
        if (start > target) {
            updateFloor(lift,-1);
        } else if (start < target) {
            updateFloor(lift,1);
        } else {
            //System.out.println("Fahrstuhl befindet sich bereits auf der %d. Etage.".formatted(lift.aktuelleEtage));
        }
    }

    public static void updateFloor(Fahrstuhl lift, int intCase){

        if(intCase == -1){
            System.out.println("Fahrstuhl fährt runter");
            do {
                System.out.println("Gegenwärtige Etage: " + lift.aktuelleEtage);
                lift.aktuelleEtage--;
            } while ( lift.aktuelleEtage > lift.zielEtage);
        }
        if(intCase == 1){
            System.out.println("Fahrstuhl fährt hoch");
            do {
                System.out.println("Gegenwärtige Etage: " + lift.aktuelleEtage);
                lift.aktuelleEtage++;
            } while (lift.aktuelleEtage < lift.zielEtage);
        }

        System.out.println("Ziel erreicht! Etage: " + lift.aktuelleEtage);
    }


    public static int getUserInputInt(Scanner scan){
        int eingabe;
        eingabe = scan.nextInt(); // -> int als Rückgabewert
        // Fallunterscheidungen für ungültige Eingaben
        // Entscheidung hinsichtlich Umgang damit
        scan.nextLine();// -> String als Rückgabewert

        return eingabe;
    }
}
