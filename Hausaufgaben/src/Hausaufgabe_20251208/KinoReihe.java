package Hausaufgabe_20251208;

import java.util.ArrayList;
import java.util.List;

public class KinoReihe {

    public static void main(String[] args) {

        System.out.println("***********--------Array--------***********");
        String[] besucher = new String[5]; //String-Array mit 5 plätzen

        //befüllen die Plätzen mit  Namen
        besucher[0] = "Anna";
        besucher[1] = "Max";
        besucher[2] = "Lisa";
        besucher[3] = "Tom";
        besucher[4] = "Sarah";

        //Gib alle Besucher aus
        for(int i = 0; i < besucher.length; i++) {
            System.out.println("Platz " + i + ": " + besucher[i]);
        }

        //Gib besucher Anzahl
        System.out.println("Anzahl Besucher: " + besucher.length);


        System.out.println("***********--------ArrayList--------***********");

        ArrayList<String> besucherList = new ArrayList<>();
        besucherList.add("Anna");
        besucherList.add("Max");
        besucherList.add("Lisa");
        besucherList.add("Tom");
        besucherList.add("Sarah");

        for(int i = 0; i < besucherList.size(); i++) {
            System.out.println(besucherList.get(i));
        }

        System.out.println("Anzahl ArrayList Besucher: " + besucherList.size());


        List<String> besucherAnzeigen = new ArrayList<>();
        besucherAnzeigen.add("Anna");

        System.out.println("anzahl list " + besucherAnzeigen.size());
    }
}

