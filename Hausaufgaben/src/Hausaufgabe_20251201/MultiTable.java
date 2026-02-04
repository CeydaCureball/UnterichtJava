package Hausaufgabe_20251201;

import java.util.Scanner;

public class MultiTable {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Bitte gib eine Zahl ein: ");
        int zahl = input.nextInt();
        System.out.println("-------------------------");

        for (int i = 1; i <= 10; i++) {
            int ergebnis = zahl * i;
            System.out.println(zahl + " x " + i + " = " + ergebnis);
        }
        System.out.println("-------------------------");
        input.close();
    }
}