package Hausaufgabe_20251204.ArraysUebungen;

public class Einkaufsliste {
    public static void main(String args[]) {

        double[] preiseArray =  {2.50, 1.20, 3.80, 0.90, 5.0};

        int[] mengenArray = {2,3,1,5,2};

        int teuerstesIndex = teuresteProduktIndex(preiseArray);

        System.out.println("----------Aufgabe---------------------");
        System.out.println("Gesamt Kosten : " + gesamtKosten(preiseArray, mengenArray) +" Euro");
        System.out.println("Das teuerste Produkt hat den Index: " + teuerstesIndex);
        System.out.println("Der Preis dieses Produkts in Euro: " + preiseArray[teuerstesIndex]);
    }

    public static double gesamtKosten(double[] preiseArray, int[] mengenArray) {

        double gesamtKosten = 0.0;

        for (int i = 0; i < preiseArray.length; i++) {
            gesamtKosten += preiseArray[i] * mengenArray[i];
        }
        return  gesamtKosten;
    }

    public static int teuresteProduktIndex(double [] preiseArray){

        int maxIndex = 0;
        double  teuresteProdukt = preiseArray[0] ;

        for (int i = 1; i < preiseArray.length; i++) {
            if(preiseArray[i]>teuresteProdukt){
                teuresteProdukt = preiseArray[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}
