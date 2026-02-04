package U007_Schleifen;

public class Inkrement {

    public static void main(String[] args) {

//        int test = 0;
//        int b;
//
//        b = ++test;
//        // test += 1; // test = test + 1;
//
//        System.out.println(test);
//        System.out.println(b);

        int letzterWerti=0;
        for(int i= 0; i <= 10; i++){
            System.out.println(i);
            letzterWerti = i;
        }
        System.out.println(letzterWerti);
    }
}
