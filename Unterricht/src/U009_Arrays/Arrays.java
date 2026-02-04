package U009_Arrays;

public class Arrays {

    public static void main(String[] args) {
        int zahl1 = 10;

        // das Array hat die feste Größe 3
        int[] zahlenArray = new int[3];  // -> 0, 0, 0

        // Index fängt immer bei 0 an
        zahlenArray[0] = 5;
        zahlenArray[1] = 30;
        zahlenArray[2] = 99;

        System.out.println("Die Speicheradresse: " + zahlenArray);

        System.out.println("Das erste Element: " + zahlenArray[0]);
        System.out.println("Das zweite Element: " + zahlenArray[1]);
        System.out.println("Das dritte Element: " + zahlenArray[2]);
        System.out.println();

        String[] stringArray = new String[4]; // leeres Array wird erstellt mit den Werten: null, null, null, null

        stringArray[0] = "Haus";
        stringArray[1] = "Ball";
        stringArray[2] = "Auto";
        stringArray[3] = "Schiff";

        System.out.println("Das erste Element: " + stringArray[0]);
        System.out.println("Das zweite Element: " + stringArray[1]);
        System.out.println("Das dritte Element: " + stringArray[2]);
        System.out.println("Das vierte Element: " + stringArray[3]);
        System.out.println();

        // zweite Schreibweise für Array Definitionen
        float[] floatArray = {10.8f, 2.2f, 11.5f};

        System.out.println("Das erste Element: " + floatArray[0]);
        System.out.println("Das zweite Element: " + floatArray[1]);
        System.out.println("Das dritte Element: " + floatArray[2]);

        floatArray[0] *= 20;
        System.out.println("Das erste Element: " + floatArray[0]);

// Lenght bestimmt die Länge/Größe des Arrays
        System.out.println("Die Größe des stringArrays ist: " + stringArray.length);

// Ausgabe aller Elemente über eine for-Schleife
        for (int index = 0; index < floatArray.length; index++) {
            System.out.println("der Wert: " + floatArray[index]);
            // erster Durchlauf index = 0 -> index++
            // zweiter Durchlauf index = 1 -> index++
            // dritter Durchlauf index = 2 -> index++

            // Jetzt bricht die Bedingung, da index = 3 ist und die Länge des Arrays auch 3 ist
            // -> 3 < 3 ist false

        }

    }
}
