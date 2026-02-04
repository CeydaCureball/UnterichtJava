package Hausaufgabe_20260114.MultipleChoiceFragen;

import java.util.*;
public class Aufgabe4 {
    public static void main(String[] args) {

        List fls = new ArrayList<>();

        fls.add("jasmine");//0
        fls.add("rose");//1
        fls.add("lotus");//2 deleted

        fls.remove(2);
        fls.add(2,"Ceyda");
        //fls.set(2, "lily"); //2 set
        System.out.println(fls);
    }
}
/*
What is the result?
    a) [jasmine, rose, lily]
    b) A runtime exception is thrown.
    c) [jasmine, lily, lotus]
    d) [jasmine, rose, lotus, lily]
*/
/* Answer:

b) A runtime exception is thrown.

Nach fls.remove(2) hat die Liste nur noch zwei Elemente(Index 0 und Index 1).
Das Element mit Index 2 existiert nicht mehr.
Deshalb wirft `fls.set(2, "lily")` eine IndexOutOfBoundsException
zur Laufzeit.

add() fügt hinzu, set() ersetzt.
add() macht die Liste größer, set() nicht.

 */