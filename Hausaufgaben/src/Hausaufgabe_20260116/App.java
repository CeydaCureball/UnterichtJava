package Hausaufgabe_20260116;

public class App {
    /*
     * 152. Given the code fragment:
     * What is the result?
     *
     * a) A NullPointerException is thrown at line n1. KORREKT!
     * b) A NullPointerException is thrown at line n2.
     * c) The length of an empty space is 0
     * d) The length of an empty space is 1
     */
    public int getLength(String msg) {
        return msg.length(); //n1
    }

    public static void main(String[] args) {
        App t = null;
        int len = 0;
        len = t.getLength(" "); //n2
        System.out.println("The length of an empty space is " + len);
    }
}
/*
Da t null ist, wird beim Methodenaufruf eine NullPointerException in der getLength() methode
  * a) A NullPointerException is thrown at line n1. korrekt
 */