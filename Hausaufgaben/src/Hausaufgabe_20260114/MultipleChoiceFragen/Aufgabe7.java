package Hausaufgabe_20260114.MultipleChoiceFragen;

import java.util.List;
import java.util.ArrayList;
public class Aufgabe7 {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();

        items.add(0, "pen0"); //Exception in thread "main" java.lang.IndexOutOfBoundsException: Index: 1, Size: 0
        items.add(1, "pen");
        items.add(2, "pencil");
        items.add(3, "erasers");
        items.add("paper");

        for (String x : items) {
            System.out.print(x + " ");
        }

    }
}
/*
What is the result?
    a) pen pencil erasers paper
    b) paper pen pencil erasers
    c) a compilation error occurs.
    d) A runtime exception is thrown.
*/
/*Answer:
c) a compilation error occurs.
String war rot, weil `items` kein Generic-Typ hat.
Man muss `List<String>` verwenden.
d) A runtime exception is thrown.
Zusätzlich  kann zur Laufzeit eine
IndexOutOfBoundsException auftreten,
wenn ein ungültiger Index verwendet wird.
Deshalb muss der Index bei einer leeren Liste 0 sein.
 */
