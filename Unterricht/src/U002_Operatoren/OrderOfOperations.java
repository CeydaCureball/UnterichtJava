package U002_Operatoren;

import java.util.ArrayList;
import U006_OOP_1.Produkte.Mars;


public class OrderOfOperations {

    public static void main(String[] args) {
     int i1 = 5*6 + 2-30; // 2
     int i2 = 2 + 6 * 5; // 32
        System.out.println("Dominic " + "Jens");
    String name1 = "Gutbrod";
    String name2 = "Mattis";

    ArrayList<String> names = new ArrayList<>();
    names.add(name1);
    names.add(name2);
    names.add("Ilg");

     System.out.println(i1);
     System.out.println(i2);
     System.out.println(addNumbers(i1,i2)); // 64 //call by value
        // System.out.println(addNumbers(32,32)
        System.out.println(combineNames("Dominic", "Jens"));
        System.out.println(combineNames(name1, name2));

        Mars marsPaket1 = new Mars("12.12.2025", "Classic", "50g");
        Mars marsPaket2 = new Mars("14.12.2025", "Eis", "45g");
        Mars marsPaket3 = new Mars("24.12.2022", "Mini", "50g");

ArrayList intListe = createArrayList(i1,i2,i1);
System.out.println(intListe);


        ArrayList marsListe = getProducts(marsPaket1, marsPaket2, marsPaket3);
        System.out.println(marsListe); // Todo: wie gebe ich die Informationen der Mars Objekte aus?
    }

    static String combineNames(String firstName, String secondName){

        return firstName + " " + secondName;
    }

    static ArrayList getProducts(Mars m1, Mars m2, Mars m3){
        ArrayList<Mars> products = new ArrayList<>();
        products.add(m1);
        products.add(m2);
        products.add(m3);
        return products;

    }

    static ArrayList createArrayList(int zahl1, int zahl2, int zahl3){
        ArrayList<Integer> zahlenListe = new ArrayList<>();
        zahlenListe.add(zahl1);
        zahlenListe.add(zahl2);
        zahlenListe.add(zahl3);
        return zahlenListe;

    }

    static double addNumbers(int a, int b){

        return a + b;
    }

    static void testMethod(String s1){

        System.out.println("Mein String ist " + s1);
        return;
    }

    double addNumbers(double a, int b){

        return a+b;
    }

    double addNumbers(double a, int b, double c){

        return a+b;
    }

}
