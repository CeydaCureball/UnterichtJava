package U000_PruefungsVorbereitung.MethodCall;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompareStrings {

    public static void main(String[] args) {
        String s1 = "Dominic";

       // boolean equal = s1.compareToIgnoreCase("dominic").equals(0)? true:false;
        List<String> names = new ArrayList<>();
        names.add("Julia");
        names.add("Peter");
        int i = 0;
        for(Iterator<String> itr = names.iterator(); itr.hasNext();)System.out.println(itr.next());
    }
}
