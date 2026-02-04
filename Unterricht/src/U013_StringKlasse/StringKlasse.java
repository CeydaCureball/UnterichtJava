package U013_StringKlasse;

public class StringKlasse {

    public static void main(String[] args) {

       /* String a = "Hallo";
        String b = "Hallo";

        System.out.println(a);
        System.out.println(b);

        String c = new String("Hallo");

        System.out.println(a == b);

        System.out.println(a == c); // Vergleicht die Speicheradresse

        System.out.println(a.equals(c)); // equals vergleicht den Inhalt

        System.out.println(a.length());

        System.out.println(a.charAt(0));
        System.out.println(a.charAt(4));
        */


        System.out.println("compareTo(): "+"A".compareTo("C"));

        String[] teile = "Hallo Welt".split(" ");
        System.out.println("Split(): "+teile[0]+" , "+teile[1]);

        System.out.println("Hallo"+" Welt" + 2026);
        String a = "Hallo";
        String b = "Welt";
        String c = a.concat(b);
        String d = a.concat("12");



    }
}
