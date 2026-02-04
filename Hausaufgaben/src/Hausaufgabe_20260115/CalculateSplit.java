package Hausaufgabe_20260115;

public class CalculateSplit {
      void main(String[] args) {
        calculateSplit(150, 0);
    }
    public  void calculateSplit(int totalBill, int numberOfPeople) {
        try{
            int perPerson = totalBill / numberOfPeople;
            System.out.println("Jeder zahlt: " + perPerson + " Euro.");
        }catch (ArithmeticException e){
            System.out.println("Fehler: Anzahl der Personen darf nicht 0 sein!");
        }

    }
}
/*Das Programm stürzt ab, weil hier eine Division durch 0 passiert
* ArithmeticException: / by zero*/