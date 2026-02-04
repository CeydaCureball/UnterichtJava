package Hausaufgabe_20260116;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Array {
    public static void main(String[] args) {
        int array[] = new int[3];
        array[2] = 1;
        array[1] = 2;
        array[0] = 3;

        for(int aElement : array){
            System.out.println(aElement);
        }
/*
        List<Integer> list = new ArrayList<>();
        list.add(2,75);
        list.add(0,25);
        list.add(1,50);

        for(int aaaa : list) {
            System.out.println(aaaa);
        }


        /*
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");

        for(Iterator<String> itr = list.iterator(); itr.hasNext();){
            System.out.println(itr.next());
        }
*/

        String[] flowers = {"lotus","lily","rose"};
        for(String flower : flowers){
            if(flower.length()<4){
                continue;
            }
            System.out.println(flower);
            if(flower.length()==4){
                break;
            }
        }
    }
}
