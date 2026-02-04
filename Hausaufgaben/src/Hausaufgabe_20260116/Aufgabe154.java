package Hausaufgabe_20260116;

public class Aufgabe154 {
    /*
     * 154. Given the code fragment:
     * What is the result?
     *
     * a) The program prints an exception stack trace    at line n1 and terminates its execution.
     * b) The program fails to compile because try and    catch blocks must be used.
     * c) The program prints:
     * The exception stack trace at line n1 followed     by d = 10
     * d) The program prints:
     *      c = 0
     *      d = 10
     */
    public static void main(String[] args) {
        int a = 10;
        int b = -1;
        int c = a / ++b; //n1 //pre increcement b = 0 a / 0 →  ArithmeticException (division by zero)
        System.out.println("c = " + c);
        int d = a / b++;
        System.out.println("d = " + d);
    }
}
//Korrekt  * a) The program prints an exception stack trace    at line n1 and terminates its execution.