package Nachhilfe.string_klasse;

public class StringPool {

    static void pool() {
        String s1 = "timo";
        String s4 = "timo";
        System.out.println(s1 == s4);

        String s2 = new String("timo");
        System.out.println(s1 == s2); // false
        System.out.println(s1.equals(s2)); // true


        String s3 = "ti" + "mo";
        System.out.println(s1 == s3);
    }




















    public static void main(String[] args) {




        /**
         * In Java gibt es einen String-Pool!
         * String-Literal = alles, was in Anführungszeichen direkt im Code steht, z.B. "hallo"
         * Alle String-Literale, die im Code vorkommen, landen in diesem Pool.
         * Das passiert schon zur Compilezeit!
         *
         * Java guckt immer vorher, ob es das Literal schon gibt, wenn ja,
         * zeigt eine neue Variable einfach auf das bereits vorhandene Literal
         */

        //String-Literale vs String-Objekte:
        String s1 = "hallo"; // "hallo" ist Literal, landet im Pool
        String s2 = "hallo"; // "hallo" ist bereits im Pool vorhanden, s2 zeigt also auf das bereits im Pool vorhandene Literal
        System.out.println(s1 == s2); //true

        String s3 = new String("hallo"); //new String() erstellt immer ein neues Objekt, s3 zeigt daher nicht auf Pool-Literal
        System.out.println(s1 == s3); //false

        String s4 = "ha" + "llo"; //Java optimiert Konkatenation, s4 zeigt auch auf dasselbe Literal wie s1 und s2
        System.out.println(s1 == s4); //true


        //Merke: Zum Vergleich von Strings IMMER!! equals()-Methode verwenden, die ist unabhängig vom Pool
        //und schaut wirklich auf die Zeichen des Strings
        System.out.println(s1 == s3); // false
        System.out.println(s1.equals(s3)); //true
    }
}
