package U016_ExceptionHandling;

public class Beispiel_App {

    public void find(int x, int y){
            int z = x / y; // Hier passiert der Fehler!
            return;
    }

    public static void main(String[] args) {
        Beispiel_App obj = new Beispiel_App();
        int[] array = {10,0};

            obj.find(array[0], array[1]); // kein return, sondern Exception bekommen!

    }
}
