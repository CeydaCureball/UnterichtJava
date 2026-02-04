package U014_MathKlasse;

public class MathKlasse {

    public static void main(String[] args) {
        /* //Math.pow()---------------------------------------------------------------------------------
        int basis = 2;
        for (int exponent=1; exponent <=9; exponent++){
            System.out.printf("Ergebnis (%d hoch %d): %.0f%n",basis,exponent, Math.pow(basis, exponent) );
        }
         */
        /* //Math.sqrt();---------------------------------------------------------------------------------
        *   double value = 16;
            double sqrt = Math.sqrt(value);

            System.out.println("Die Wurzel aus " + value + " ist -> " + sqrt);
        * */
        /* // Math.abs();---------------------------------------------------------------------------------
        int number = +5;
        System.out.println("Original Number = " + number);
        System.out.println("Absolute Number = " + "Math.abs( " + number + " ) = " + Math.abs(number));


        number = -5;
        System.out.println("Original Number = " + number);
        System.out.println("Absolute Number = " + "Math.abs( " + number + " ) = " + Math.abs(number));

        //Math.abs(+0) == 0;
        //Math.abs(-0) == 0
        //Math.abs(Double.NaN) == NaN;
        //Math.abs(Double.NEGATIVE_INFINITY) == Infinity;
         */

        /* //Math.floor();---------------------------------------------------------------------------------
        double positiv = 3.8;
        double negativ = -3.8;

        // Abrunden von positiven Zahlen
        System.out.println("Floor von " + positiv + " ist: " + Math.floor(positiv));
        // Ergebnis: 3.0

        // Abrunden von negativen Zahlen
        System.out.println("Floor von " + negativ + " ist: " + Math.floor(negativ));
        // Ergebnis: -4.0 (da -4 kleiner ist als -3.8)
         */

        /* //Math.round() ---------------------------------------------------------------------------------
        long gerundet1 = Math.round(5.4); // Ergebnis: 5
        long gerundet2 = Math.round(5.5); // Ergebnis: 6
        long gerundet3 = Math.round(-5.5); // Ergebnis: -5 (Rundung zu +∞)

        float x = 4567.9874f;

        // find the closest long for these floats
        System.out.println(Math.round(x));
        //---> 4568
        System.out.println(Math.round(-5.1));  // --> -5
        System.out.println(Math.round(-5.9));  // -->-6
         */

        /* // Math.min(), Math.max()---------------------------------------------------------------------------------
        System.out.println(Math.min(3, 7) );        //int       Ergebnis 3
        System.out.println(Math.max(10L, 4L));      //long      Ergebnis 10
        System.out.println(Math.min(3.5, 2.1));     //double    Ergebnis 2.1
        System.out.println(Math.max(2.3f, 9.1f));   //float     Ergebnis 9.1

         */

        /* // Math.random()-----------------------------------------------------------------------------------
        //double x = Math.random(); // return immer in double 0.0 und kleiner 1.0 , 0.999999999999

        //double x = Math.random()*10; // return immer in double 0.0 und 9.999999999

        //int y = (int) (Math.random()*10); // zwischen 0 und 9

        //int y = (int) (Math.random()*10)+1; // zwischen 1 und 10

        // Formel Ende - Start +1
        // 5,6,7,8,9,10 = 6
        // 10-5+1 = 6

        //int y = (int) (Math.random()*6)+5; // zwischen 5 und 10

        //double x = (Math.random()*10)+5; // retun immer in double 0.0 und 1.0


        System.out.println(y);
        */
    }

}
