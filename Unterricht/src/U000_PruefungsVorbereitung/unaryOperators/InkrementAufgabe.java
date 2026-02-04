package U000_PruefungsVorbereitung.unaryOperators;

public class InkrementAufgabe {
    public static void main(String[] args) {
        System.out.println("Frage 1");

        int value = 10;
        int a = ++value;
        int b = value;
        int c = value++;

        if(a<= b && a <= c){
            if(b <= c){
                a = ++b;
            } else{
                a = ++c;
            }
        }
        System.out.println(a);

        System.out.println("===========");


        System.out.println("Frage 2");

        int x = 3;
        x = ++x + x++;
        x = --x - x--;
        System.out.println(x);

        System.out.println("===========");
    }
}
