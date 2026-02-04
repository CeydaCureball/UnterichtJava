package U009_Arrays.ArrayVertiefung;

public class Main {
    public static void main(String[] args) {
        // wir möchten ein Auto Array erstellen

        Auto auto1 = new Auto("Audi" , "A6", 300, 70000f);
        Auto auto2 = new Auto("Audi" , "A1", 70, 20000f);
        Auto auto3 = new Auto("Audi" , "A7", 320, 100000f);

        /*
        auto1.printInfo();
        auto2.printInfo();
        auto3.printInfo();
         */

        // Erstelle ein Auto Array | Bei einem Array steht immer vor den [] der Datentyp
        // in unserem Fall ist es der Datentyp (Klasse) Auto
        Auto[] autoArray = {auto1, auto2, auto3};

        int arrayGroeße = 20;
        Auto[] autoArrayMitSchleife = new Auto[arrayGroeße];

        // Wir lassen die Schleife 10x laufen
        for (int i = 0; i < arrayGroeße; i++)
        {
            Auto auto = new Auto("Audi", "A5", 200, 45000f); // erstellt ein neues Objekt, bei jedem Schleifendurchlauf
            autoArrayMitSchleife[i] = auto;
        }

        for (int i = 0; i < autoArrayMitSchleife.length; i++) {
            autoArrayMitSchleife[i].printInfo();
        }

        System.out.println("Länge des Arrays: " + autoArrayMitSchleife.length);
    }
}
