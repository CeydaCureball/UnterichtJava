package Hausaufgabe_20260115;
/*
 * 117. Which three classes represent runtime exceptions?
 * a) OutOfMemoryException
 * b) ArithmeticException
 * c) IllegalArgumentException
 * d) ArrayIndexOutOfBoundsException
 * e) NullPointerError
 */

public class App {
    /*
     * 142. What is the result?
     * a) 0
     * b) Exception.0
     * c) Exception.
     * d) A compilation error occurs.
     */
    public int getLength(String str) {
        try {
            return str.length(); //// <-- burada hata
        } catch (Exception e) {
            System.out.println("Exception.");
        }
        return 0;
    }

    public static void main(String[] args) {
        App obj = new App();
        String s = null;
        int len = obj.getLength(s);
        System.out.println(len);
    }
}