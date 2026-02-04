package U010_ArrayListsUebung;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Uebung {

    public static void main(String[] args) {

        ArrayList<String> namen = new ArrayList<>(); //String grose
        namen.add(0,"Max");
        namen.add("Lisa");
        namen.add("25"); //"25";

        System.out.println(namen.size()); //size()

        for(int i = 0; i < namen.size(); i++) {
            System.out.println(namen.get(i)); //namen.get(i)
        }

        String erster = namen.get(0);
        String zweiter = namen.get(1);



// 1.
        ArrayList<String> a = new ArrayList<String>();

// 2.
        ArrayList<String> b = new ArrayList<>();

// 3.
        ArrayList<Integer> c = new ArrayList<>();

// 4.
        ArrayList<Integer> d = new ArrayList<>();

// 5.
        ArrayList<Double> e = new ArrayList<>();

// 6.
        List<String> f = new ArrayList<String>();

// 7.
        ArrayList<String> g = new ArrayList<String>(10);

// 8.
        ArrayList<String> h;
        h = new ArrayList<>();
        h.add("Test");

// 9.
        ArrayList<String> i = new ArrayList<>(Arrays.asList("A", "B", "C")) ;

// 10.
        ArrayList<String> j = new ArrayList<>(Arrays.asList("A", "B"));
    }
}
