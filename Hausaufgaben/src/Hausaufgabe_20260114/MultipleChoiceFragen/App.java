package Hausaufgabe_20260114.MultipleChoiceFragen;


//Aufgabe 1

public class App {
    public void find(int x, int y) {
        try {
            int z = x / y;
        } catch (Exception e) {
            System.out.println("find() - exception");
        }
    }

    public static void main(String[] args) {
        App obj = new App();
        int[] array = {10, 0};
        try {
            obj.find(array[0], array[1]);
        } catch (ArithmeticException ae) {
            System.out.println("main() - exception");
        }
    }
}
/*
 What is the result?
a) find() - exception
b) find() - exception, main() - exceptio
c) A compilation error occurs.
d) main() - exception
*/

/*Answer:
a) find() - exception
Der Code versucht, eine Zahl durch Null zu teilen (10 / 0). Deswegen  entsteht eine ArithmeticException in der Methode find().
Da der Fehler bereits in der Methode find() abgefangen wird,erreicht er  catch-Block in der main-Methode nicht.
 */