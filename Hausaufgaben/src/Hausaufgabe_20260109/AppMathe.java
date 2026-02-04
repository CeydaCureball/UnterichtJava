package Hausaufgabe_20260109;

import java.util.Random;

public class AppMathe {


    public static double berechneKreisumfang(double radius) {
        return 2 * Math.PI * radius;
    }
    public static int myMin(int a, int b) {
        return (a < b) ? a : b;
    }
    public static String zufallsName(String[] namen) {
        Random rand = new Random();
        int index = rand.nextInt(namen.length);
        return namen[index];
    }

    public static void aufgabe1(){
        double radius = 5;
        double umfang = berechneKreisumfang(radius);
        System.out.println("Kreisumfang: " + umfang);
    }

    public static void aufgabe2(){
        double potenz = Math.pow(535, 353);
        double wurzel81 = Math.sqrt(81);
        int absolut = Math.abs(-12);

        System.out.println("535^353: " + potenz);
        System.out.println("Quadratwurzel von 81: " + wurzel81);
        System.out.println("Absolutwert von -12: " + absolut);
    }

    public static void aufgabe3(){
        double zahl = 7.56;
        System.out.println("Abrunden (floor): " + Math.floor(zahl));
        System.out.println("Aufrunden (ceil): " + Math.ceil(zahl));
        System.out.println("Kaufmännisch runden: " + Math.round(zahl));

        /*Erklärung

              Math.floor(): Rundet immer ab zur nächstkleineren ganzen Zahl
                → 7,56 → 7
              Math.round(): Rundet kaufmännisch ab 0,5 auf unter 0,5 ab
                → 7,56 → 8
          */

    }

    public static void aufgabe4(){
        int z = 5;
        double wurzel = Math.sqrt(z);
        System.out.println("Quadratwurzel von 5: " + wurzel);
    }

    public static void aufgabe5(){
        System.out.println("Kleinere Zahl (3,7): " + myMin(3, 7));
        System.out.println("Kleinere Zahl (10,4): " + myMin(10, 4));
        System.out.println("Kleinere Zahl (5,5): " + myMin(5, 5));
    }

    public static void bonusVergleichen(){
        Random rand = new Random();

        int zahl1 = rand.nextInt(100) + 1;
        int zahl2 = rand.nextInt(100) + 1;

        int groesser = Math.max(zahl1, zahl2);
        int differenz = Math.abs(zahl1 - zahl2);
        double mittelwert = (zahl1 + zahl2) / 2.0;
        double wurzelMittelwert = Math.round(Math.sqrt(mittelwert) * 100.0) / 100.0;

        System.out.println("Zahl 1: " + zahl1);
        System.out.println("Zahl 2: " + zahl2);
        System.out.println("Größere Zahl: " + groesser);
        System.out.println("Differenz: " + differenz);
        System.out.println("Mittelwert: " + mittelwert);
        System.out.println("Wurzel des Mittelwerts: " + wurzelMittelwert);
    }
    public static void bonusWheelofNames(){
        String[] klasse = {"Anna", "Ben", "Clara", "David"};
        System.out.println("Zufälliger Name: " + zufallsName(klasse));
    }

    public static void main(String[] args) {

        aufgabe1();
        aufgabe2();
        aufgabe3();
        aufgabe4();
        aufgabe5();
        bonusVergleichen();
        bonusWheelofNames();

    }
}
