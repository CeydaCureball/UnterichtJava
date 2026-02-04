package Hausaufgabe_20260114.MultipleChoiceFragen;

public class Aufgabe2 {
    public static void main(String[] args) {
        int[] num1 = new int[3];
        int[] num2 = {1, 2};
        num2 = num1;
        System.out.println(num1.length + " : " + num2.length);
    }
}
/*
What is the result?
    a) An ArrayIndexOutOfBoundsException is thrown at run time.
    b) 3 : 3
    c) 3 : 2
    d) A compilation error occurs.
*/
/*Answer:
b) 3 : 3
In java werden bei Arrays  nur die Referenzen kopiert, nicht die Objekte selbst, deswegen `num2 = num1` zeigen beide Variablen auf dasselbe Array.
Dieses Array num2 hat die Länge 3.
*/

