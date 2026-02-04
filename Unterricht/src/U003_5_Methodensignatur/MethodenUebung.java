package U003_5_Methodensignatur;

public class MethodenUebung {
    public static void main(String[] args) {
        String name1 = "Dominic";
        String name2 = "Jens";
        String name3 = "Lukas";

        greet();
        greetWithThreeNames(name1, name2, name3);

        String result = greetReturnString(name1, name2, name3);
        System.out.println(result);
        System.out.println("Ende");
    }
    // Was tut meine Methode?
    // Begrüßung auf der Konsole ausgeben
    // Wie?
    static void greet(){
         System.out.println("Hallo Jens!");
         return;
    }
    // Was: Begrüßung ausgeben auf der Konsole plus Strings (Namen)
    // Wie:
    static void greetWithThreeNames(String name1, String name2, String name3){
    System.out.println("Hallo " + name1 +" "+ name2 +" "+ name3+'!'+ "Mit void Methode");
    // Ausgabe: Hallo Jens Dominic Lukas
    }

    static String greetReturnString(String name1, String name2, String name3){
        String ergebnis = "Hallo " + name1 +" "+ name2 +" "+ name3+'!' + "Mit String Methode";
        // gibt String Hallo name1 name2 name3! zurück
        return ergebnis;
    }







    // System.out.println("Hallo " + "Jens!")
}
