package Nachhilfe.increment_decrement;

public class A4 {
    public static void main(String[] args) {
        int a = 2;
        int b = 5;

        if (a++ > ++b) {
            a = ++b + a++;
        } else {
            b = a++ + ++b;
        }

        System.out.println(a);
        System.out.println(b);
    }
}
