package U015_SpezielleKlassen;

import java.util.ArrayList;
import java.util.*;
import java.lang.Math;

public class TestClass {
    public static void main(String[] args){
        ArrayList<String> lootPool = new ArrayList<>(Arrays.asList("Schwert", "Schild", "Heiltrank", "Gold"));
        Random würfel = new Random();
        double PI = Math.PI;
        Iterator<String> iter = lootPool.iterator(); // was macht iterator()? Was ist Iterator?
        while (iter.hasNext()) {
            String item = iter.next();
            int chance = würfel.nextInt(100); // 0 - 99
            System.out.println("Chance: " + chance);
            if (chance < 50) { //0 - 49 wird behandelt ; alles über 50 wird ignoriert
                System.out.println("Gefunden: " + item);
                iter.remove();
                //lootPool.remove();
            }
    }
    System.out.println(lootPool);

    }
}


//https://learn.microsoft.com/en-us/users/lukasilg-6874/transcript/vy0kqi3k30zl8w0