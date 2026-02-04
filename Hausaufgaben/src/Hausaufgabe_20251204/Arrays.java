package Hausaufgabe_20251204;

class Arrays {

    public static void  main(String[] args) {
        System.out.println("----------Aufgabe 1---------------------");
        //Aufgabe 1:
        /*Erstelle 2 verschiedene Arrays, welche unterschiedliche Datentypen speichern
        -Fülle die Arrays mit jeweils 4 Werten
        -Fülle sie direkt bei der Initialisierung mit Werten
        -Gebejeweils das 1. Und 3. Element in der Konsole aus
        */


        String[] tiersArray = {"Katze", "Hund", "Vogel", "Fisch"};
        int[] numbersArray = {60, 8, 52, 3};

        System.out.println("Das 1. Tier ist: " + tiersArray[0]);
        System.out.println("Das 3. Tier ist: " + tiersArray[2]);


        System.out.println("Die 1. Zahl ist: " + numbersArray[0]);
        System.out.println("Die 3. Zahl ist: " + numbersArray[2]);


        System.out.println("----------Aufgabe 2---------------------");

        /*Aufgabe 2 :
        *-Erstelle ein Array mit 4 leeren Plätzen (wähle selbst ein Datentyp)
        *-Fülle das Array über die Indizes (array[0] = ..., ...)
        * -Gebe das Array mithilfe einer for-Schleife aus
        */


        char[] buschtaibierenArray = new char[4];
        buschtaibierenArray[0] = 'C';
        buschtaibierenArray[1] = 'E';
        buschtaibierenArray[2] = 'Y';
        buschtaibierenArray[3] = 'D';

        for (int i = 0; i < buschtaibierenArray.length; i++) {
            System.out.println(buschtaibierenArray[i] + " ");
        }
        System.out.println("----------Aufgabe 3---------------------");
        /*
        * Aufgabe 3:
        * -Erstelle ein int Array und fülle es mit5 Werten
        * -Gehe das Array mithilfe einer for-Schleife durch
        * -Prüfe nun jedes Element des Arrays in der Schleife, ob es gerade oder ungerade ist
        * -Gebe eine jeweilige Nachricht in der Konsole aus, ob die Zahl gerade oder ungerade ist*/

        int[] isGeradeArray = {85,3,4,96,77};
        for (int i = 0; i < isGeradeArray.length; i++) {
            if(isGeradeArray[i] % 2 == 0)
                System.out.println(isGeradeArray[i] + " ist gerade ");
            else
                System.out.println(isGeradeArray[i] + " ist  ungerade ");
            }
    }

}