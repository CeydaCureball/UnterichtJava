package Hausaufgabe_20260116;
/*
 * 147. Given the code fragment:
 * What is the result?
 *
 * a) 4 KORREKT!
 * b) 3
 * c) A runtime exception is thrown.
 * d) A compilation error occurs.
 */
public class Aufgabe147 {
    public static void main(String[] args) {
        boolean flag = false;
        int count = 0;
        do {
            ++count;
            if (count > 3) {
                flag = true;
                System.out.println(count);
            }
        } while (flag == false);
    }
}
/*
 * a) 4 KORREKT!
count = 1 count > 3 false
count = 2 count > 3 false
count = 3 count > 3 false
count = 4 count > 3 true
flag = true
System.out.println(4);
 */