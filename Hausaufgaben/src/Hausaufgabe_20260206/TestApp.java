package Hausaufgabe_20260206;

public class TestApp {
    public static void main(String[] args) {

        // Objekterstellung
        Nachricht nachricht = new Nachricht("Hallo Welt!");
        Email email = new Email("Texttext", "test@test.de", "testBetreff");
        Sms sms = new Sms("Texttext", "123456789");

        // Methodenaufrufe
        nachricht.senden();
        email.senden();
        sms.senden();

        /*

        List<Nachricht> nachrichtenListe = new ArrayList<>();


        nachrichtenListe.add(new Nachricht("Hallo Welt!"));
        nachrichtenListe.add(new Email("Texttext", "test@test.de", "testBetreff"));
        nachrichtenListe.add(new Sms("Texttext", "123456789"));


        System.out.println("--- ********** ---");

        for (Nachricht n : nachrichtenListe) {
            n.senden();
        }
      */
    }
}