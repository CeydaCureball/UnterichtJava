package Nachhilfe.string_klasse;

public class StringConcat {

    public static void main(String[] args) {
        System.out.println(1 + 2 + "A" + 1 + 2);
        System.out.println("A" + (1 + 2));
    }



















    static void hinweis1() {
        String s1 = "timo";
        String s2 = "lukas";

        //Diese beiden Zeilen machen genau dasselbe
        s1 += s2;
        s1 = s1.concat(s2);
    }

    static void hinweis2() {
        /**
         * Java liest Verkettungen von links nach rechts!
         * Sobald in einer Verkettung (+) ein String vorkommt, wird alles darauf folgende als
         * String-Konkatentation gewertet, d.h. es wird nicht mehr mathematisch gerechnet, sondern
         * einfach aneinandergehangen
         */

        String s1 = 1 + 2 + "A"; //1+2 wird ganz normal gerechnet
        String s2 = "A" + 1 + 2; //1+2 werden zu 12 aneinandergehangen, weil vor 1+2 ein String kam
        String s3 = 1 + 2 + "A" + 1 + 2;
    }
}
