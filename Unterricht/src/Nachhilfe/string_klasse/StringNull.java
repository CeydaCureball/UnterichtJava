package Nachhilfe.string_klasse;

public class StringNull {

    public static void main(String[] args) {
        String s = null;
     //   s.trim();

        System.out.println("Hallo" + s);

    }



















    static void hinweis1() {
        /**
         * Ich kann Strings, die null sind, aneinanderhängen und ausgeben, die Ausgabe ist dann "null"
         */
        String s1 = "timo";
        String s2 = null;
        System.out.println(s1 + s2); //Ausgabe: timonull
    }

    static void hinweis2() {
        /**
         * Achtung NullPointerException!!
         * Ich kann auf Strings, die null sind, keine Methoden aufrufen!
         */
        String s = null;
        s = s.trim(); //NullPointerException
    }
}
