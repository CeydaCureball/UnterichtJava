package Hausaufgabe_20260206;

public class Email extends Nachricht {
    private String empfaengerEmail;
    private String betreff;

    public Email(String text, String empfaengerEmail, String betreff) {
        super(text);
        this.empfaengerEmail = empfaengerEmail;
        this.betreff = betreff;
    }

    @Override
    public void senden() {
        System.out.println("Ihre Email an: " + empfaengerEmail +
                " mit dem betreff: " + betreff +
                " und dem Inhalt: " + text + " wurde versendet");
    }
}