package Hausaufgabe_20260108;

public class Losungen {


   void main(String[] args) {
        String s1 = "Java lernen";
        String s2 = "java lernen";
        String s3 = "Python lernen";
        String s4 = " macht Spaß";
        String s5 = "eins,zwei,drei";
        String s6 = "";


        vergleicheMethod(s1, s2);
        lexikografischMethod(s1, s3);
        concatMethod(s1, s4);
        ersetzMethod(s1);
        enthaeltMethod(s1);
        teilenMethod(s5);
        positionFinden(s1);
        leerKontrolle(s6);
    }

    public  void vergleicheMethod(String s1, String s2){
            boolean ergebnis = s1.equals(s2);
            if(ergebnis)
                System.out.println("S1 und S2 auf gleichen Inhalt.");
            else
                System.out.println("S1 und S2 nicht auf gleichen Inhalt.");
    }

    public  void lexikografischMethod(String s1, String s3){
        int ergebnis = s1.compareTo(s3);
        System.out.println("Lexikografischer Wert: " + ergebnis);
        if(ergebnis < 0) {
            System.out.println("S1 kommt im Alphabet vor s3.");
        }
    }

    public  void concatMethod(String s1, String s4) {
        String ergebnis = s1.concat(s4);
        System.out.println("Zusammen: " + ergebnis);
    }

    public  void ersetzMethod(String s1) {
        String s1Neu = s1.replace('a', '@');
        System.out.println("Ersetzt: " + s1Neu);
    }

    public  void enthaeltMethod(String s1) {
        boolean enthaeltTest = s1.contains("test");
        System.out.println("Enthält s1 'test'? : " + enthaeltTest);
    }

    public  void teilenMethod(String s5) {
        String[] strings = s5.split(","); // Speichern im Array
        for (String string : strings) {
            System.out.println("Array-Element: " + string);
        }
    }

    public  void positionFinden(String s1) {
        int position = s1.indexOf('e');
        System.out.println("Position von 'e' in s1: " + position);
    }

    public  void leerKontrolle(String s6) {
        if (s6.isEmpty())
            System.out.println("s6 ist leer.");
        else
            System.out.println("s6 ist nicht leer.");
    }


    public  void vergleicheManuell(String s1, String s2) {
        // 1. Zuerst prüfen, ob die Länge überhaupt gleich ist
        if (s1.length() != s2.length()) {
            System.out.println("Ergebnis: Nicht gleich (unterschiedliche Länge)");
            return;
        }
        // 2. Mit einer Schleife jedes Zeichen einzeln vergleichen
        boolean istGleich = true;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                istGleich = false;
                break;
            }
        }
        // 3. Endergebnis ausgeben
        if (istGleich) {
            System.out.println("Ergebnis: S1 und S2 sind identisch.");
        } else {
            System.out.println("Ergebnis: S1 und S2 sind nicht gleich.");
        }
    }
}
