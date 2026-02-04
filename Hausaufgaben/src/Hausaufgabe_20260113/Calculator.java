package Hausaufgabe_20260113;

public class Calculator {
    public static void calculate(){
        String input = "10a";

        try{
            int value = Integer.parseInt(input);
            int result = value / 0;
            System.out.println("Ergebnis: " + result);
        } catch (NumberFormatException e) {
            System.out.println("Fehler: Ungültige Zahleneingabe.");

        } catch (ArithmeticException e) {
            System.out.println("Fehler: Division durch 0.");
        }
    }
}
