package U008_SchleifenÜbung.Szenario1;
import java.util.Scanner;
public class CustomerCounter {

    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        boolean  exitProgramm = false;
        int counter;
        int choice;
        while(!exitProgramm){

            System.out.println("Wie viele Kunden sind angekommen?");
            counter = scanner.nextInt();
            kundenImHausReduzieren(counter);
            choice = newCustomerArrived();

            // TODO: weitere Guard Clauses für andere ungültige Eingaben
            if(choice == 1){
                exitProgramm= true;
                System.out.println("Programm wird beendet");
            }

        }
    }

    public static void kundenImHausReduzieren(int counter){
        while(counter >= 0){
            System.out.println("Es sind noch " + counter +" Kunden im Haus");      // Work in Progress

            counter--;
        }
    }

    public static int newCustomerArrived(){
        // Bedingung um die äußere Schleife zu beenden?
        System.out.println("Sind neue Kunden dazugekommen? (0) ja / (1) nein");
        int choice = scanner.nextInt();
        return choice;
    }
}
