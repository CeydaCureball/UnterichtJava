package Hausaufgabe_20251204.ArraysUebungen;

import java.util.Arrays;

public class Temperaturen {

    public static void main(String[] args) {

        int[] temperaturen = {18,22,20,25,23,19,21};


        tempJedenTag(temperaturen);
        System.out.println("Durchschnitt Temp für diese Woche : "+ durchschnitteTemp(temperaturen));

    }

    public static void tempJedenTag(int[] temperaturen) {
        for (int i = 0; i < temperaturen.length; i++) {
            System.out.println("Tag " + i + ": " + temperaturen[i]);
        }
    }
    public static double durchschnitteTemp(int[] tempArray){
        int gesamt = 0;

        /*for (int temp : tempArray) {
            gesamt += temp;
        }*/
        for (int i = 0; i < tempArray.length; i++) {
            gesamt += tempArray[i];
        }

        double durchschnitt = (double) gesamt / tempArray.length;
        double gerundet = Math.round(durchschnitt * 100.0) / 100.0;

        return gerundet;
    }
}
