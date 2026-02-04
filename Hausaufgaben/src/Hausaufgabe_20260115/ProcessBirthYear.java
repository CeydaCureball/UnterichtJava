package Hausaufgabe_20260115;

public class ProcessBirthYear {
    public void main(){
        processBirthYear("neunzehnhundertneunzig");
    }
    public void processBirthYear(String input) {

       try{
           int year = Integer.parseInt(input);
           System.out.println("Geburtsjahr: " + year);
       }catch(NumberFormatException e){
           System.out.println("Fehler: Bitte eine gültige Jahreszahl eingeben.");
       }

    }
}
//NumberFormatException: For input string: "neunzehnhundertneunzig"
//parseInt = String → Zahl
