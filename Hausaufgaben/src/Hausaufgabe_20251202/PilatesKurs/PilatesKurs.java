package Hausaufgabe_20251202.PilatesKurs;

import java.util.Scanner;

public class PilatesKurs {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Kurs meinPilatesKurs = new Kurs();

        System.out.println("Welcome to the Pilates Kurs");


        while(!meinPilatesKurs.istVoll()){

            System.out.println("Geben Sie Namen ein oder 'exit' zum Beenden:");
            String eingabe = input.nextLine();

            if (eingabe.isEmpty()) {
                System.out.println("Bitte einen Namen eingeben.");
                continue;
            }

            if(eingabe.equalsIgnoreCase("exit")){
                System.out.println("Anmeldung wurde von Sarah gestoppt!: ");
                break;
            }

            boolean anmelden = meinPilatesKurs.anmelden();
            if(anmelden){
                System.out.println("Anmeldung erfolgreich!!");
                System.out.println("Verbleibende Plätze: " + meinPilatesKurs.getFreiPlatze());
            }
        }

        if(meinPilatesKurs.istVoll()){
            System.out.println("Der Kurs ist voll: " +  meinPilatesKurs.MAX_KAPAZITAET );
        }

        System.out.println("Programm beendet!");
        input.close();

    }
}
