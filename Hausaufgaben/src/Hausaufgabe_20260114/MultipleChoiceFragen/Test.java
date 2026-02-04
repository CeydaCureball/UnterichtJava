package Hausaufgabe_20260114.MultipleChoiceFragen;

//Aufgabe3

class A {
    public A (int pass) {
        pass = 5;
        System.out.println("Test passed!");
    }
}
public class Test {
    public static void main ( String args[] ) {
        A s = new A(10);
    }
}
/*
What is the result?
    a) A runtime exception is thrown because class Test has no default constructor.
    b) A compilation error occurs because class A has no default constructor.
    c) Test Passed!
    d) 5
*/
/*Answer
  b) A compilation error occurs because class A has no default constructor.
Hier gibt es einen Compilation Error, weil wir einen Konstruktor mit Parametern definiert haben(int pass).
Die Klasse A hat keinen Default-Konstruktor.

Wenn wir diesen Code ausführen wollen, müssen wir beim Erstellen von A einen int-Wert übergeben, also new A(value).
 */