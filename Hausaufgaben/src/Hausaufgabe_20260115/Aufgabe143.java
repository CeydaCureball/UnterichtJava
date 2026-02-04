package Hausaufgabe_20260115;

public class Aufgabe143 {
    /*
     * 143. What is the result?
     * a) Nothing is printed.
     * b) 0000 followed by an ArrayIndexOutOfBoundsException stack trace
     * c) Compilation fails
     * d) 00000
     */
    public static void main(String[] args) {
        int[] array = new int[5]; //-> 0,0,0,0,0
        for (int idx = 1; idx <= array.length; idx++)
            System.out.print(array[idx]); //java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    }
}