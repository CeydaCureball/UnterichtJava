package Hausaufgabe_20251204.ArraysUebungen;

public class PunktZahlen {

    public static final int BESTANDEN = 50;

    public static void main(String[] args) {
        int[] punktArray = {45, 67, 89, 34, 92, 78, 56};

        // Kurz Weg: System.out.println(Arrays.stream(punktArray).max().getAsInt());

        System.out.println("Max Punkt: " + maxPunkt(punktArray));
        System.out.println("Bestanden Zahl: " + bestandenZahl(punktArray));
    }
    public static int maxPunkt(int [] punktArray) {
        int maxPunkt = punktArray[0] ;
        for (int i = 1; i < punktArray.length; i++) {
            if(punktArray[i]>maxPunkt){
                maxPunkt = punktArray[i];
            }
        }
        return maxPunkt;
    }

    public static int bestandenZahl(int [] punktArray){
        int bestandenZahl = 0;
        for(int i = 0; i < punktArray.length; i++){
            if(punktArray[i] >= BESTANDEN){
                bestandenZahl ++;
            }
        }
        return bestandenZahl;
    }
}
