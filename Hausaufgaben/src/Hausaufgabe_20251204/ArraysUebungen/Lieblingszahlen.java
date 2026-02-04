package Hausaufgabe_20251204.ArraysUebungen;


public class Lieblingszahlen {
    public static void main(String[] args) {
        int [] lieblingszahlen = {7, 13, 21, 42, 99};

        System.out.println("Erste Zahl: " + lieblingszahlen[0]);
        System.out.println("Letzte Zahl: " + lieblingszahlen[4]);

        int summe = 0;
        for (int i = 0; i < lieblingszahlen.length; i++) {
            summe += lieblingszahlen[i];
        }

        System.out.println("Summe: " + summe);
        System.out.println();
    }
}