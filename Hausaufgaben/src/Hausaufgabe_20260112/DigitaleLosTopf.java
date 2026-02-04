package Hausaufgabe_20260112;

import java.lang.reflect.Array;
import java.util.*;

public class DigitaleLosTopf {
    public static void main(String[] args) {

        List<String> schuelerName =  new ArrayList<>(Arrays.asList("A", "S", "H", "G", "B" , "C"));

        Random random = new Random();

        Iterator<String> iter = schuelerName.iterator();

        //Wiederholen, bis die Liste leer ist
        while (!schuelerName.isEmpty()) {

            int index = random.nextInt(schuelerName.size());
            String name = schuelerName.remove(index);

            System.out.println("Removed: " + name);
        }


    }
}
