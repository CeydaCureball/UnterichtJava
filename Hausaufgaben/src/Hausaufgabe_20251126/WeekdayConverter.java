package Hausaufgabe_20251126;

import java.util.Scanner;

public class WeekdayConverter {

/*
Aufgabe 1.2: Mini-Wochentagsausgabe

Aufgabe: Schreibe einen Switch,
der Zahlen (1-7) in Wochentage umwandelt.

1 = Montag
2 = Dienstag
...
7 = Sonntag

Pushe deinen Code in das Repository!

 */

    public static void main(String[] args) {
        // Was ist der Wertebereich von int? Bzw. was sind gültige int Werte? Ganzzahlen ( -2 Mrd bis +2 Mrd)
        // nextLine(); -> Vermutung: wir bekommen den Datentyp String bis zum Zeilenumbruch
        // nextInt(); -> Vermutung: wir bekommen eine Ganzzahl -> passt
        // The hasNextInt() method returns true if the next token represents a number
        // Eingabe -> Scanner

        Scanner nummernFeld;  // -> Deklaration: Datentyp Bezeichner
        nummernFeld= new Scanner(System.in);  // -> Initialisierung -> (Instanziierung)

        String day; // -> Datentyp Bezeichner -> Deklaration
        System.out.println("Gib eine Zahl zwischen 1-7 ein"); // Output auf der Konsole
        day = nummernFeld.nextLine(); // Initialisierung <- es wird gespeichert was... vom User auf der Tastatur eingegeben wird in die Konsole (input Stream)

        String dayAsString ="";

        switch(day){ //
            case "1":
                dayAsString = "Monday";
                break;
            case "2":
                dayAsString = "Tuesday";
                break;
            case "3":
                dayAsString = "Wednesday";
                break;
            case "4":
                dayAsString = "Thursday";
                break;
            case "5":
                dayAsString = "Friday";
                break;
            case "6":
                dayAsString = "Saturday";
                break;
            case "7":
                dayAsString = "Sunday";
                break;
            default:
                dayAsString = "Unbekannter Tag";
                break;
        }
        System.out.println("Der "+ day +". Tag ist auf Englisch "+ dayAsString);

    }

}
