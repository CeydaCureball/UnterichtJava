package Hausaufgabe_20260206;

public class Sms extends Nachricht {
    private String empfaengerNummer;

    public Sms(String text, String empfaengerNummer) {
        super(text);
        this.empfaengerNummer = empfaengerNummer;
    }

    @Override
    public void senden() {
        System.out.println("Ihre SMS an: " + empfaengerNummer +
                " mit Inhalt: " + text + " wurde versendet");
    }
}