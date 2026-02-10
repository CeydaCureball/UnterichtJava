package U019_Vererbung;


import java.util.ArrayList;
import java.util.List;

class Hauptprogramm {
/*
    public static void main(String[] args){
        Nachricht n1 = new Nachricht("Hallo welt");
        Email e1 = new Email("Dies ist eine Test-Email", "Email@email.de", " Test Email");

        n1.senden();
        e1.senden();
    }
    */


    public static void main(String[] args) {

        // Polymorphie: Die Variable ist vom Typ "Tier",
        // aber sie hält Objekte von Unterklassen.
        /*
        Tier meinTier1 = new Hund();
        Hund hund1 = (Hund) meinTier1;
        hund1.tuwasHund();

        Tier meinTier2 = new Katze();
        Katze katze1 = (Katze) meinTier2;
        katze1.tuwasKatze();
         */

// Wir erstellen eine Liste, die Objekte vom Typ "Tier" speichern kann
        List<Tier> tierZoo = new ArrayList<>();

// Wir fügen verschiedene Tiere hinzu
        tierZoo.add(new Hund());
        tierZoo.add(new Katze());
        tierZoo.add(new Hund());
        tierZoo.add(new Tier()); // Ein ganz normales Tier

        // Wir verarbeiten die Liste, ohne den genauen Typ zu kennen
        System.out.println("--- Zoo Konzert ---");
        for (Tier t : tierZoo) {

            if (t instanceof Hund) { // ich kann hier abfragen ob das tier vom typ Hund ist.
                Hund h1 = (Hund) t;  // verhindert ClassCastException
                h1.tuwasHund();
            }

            if (t instanceof Katze) {
                Katze k1 = (Katze) t;
                k1.tuwasKatze();
            }

            t.machLaut();

            //t.tuwasHund(); // hier kommt error
            //t.tuwasKatze();// hier kommt error
        }



/* // Hier Zoo beispiel.
    public static void main(String[] args){

        Ente quacki = new Ente("quacki", 1, 2.5f);
        quacki.gibtLaut();
        Tiger tigger = new Tiger("Tigger", 18, 300.0f);
        tigger.gibtLaut();

        Tier t1 = new Tier("Terminator", 21, 80.0f);
        t1.gibtLaut();
        t1.bewegung();

        Loewe leo = new Loewe("Leo", 12, 290.0f);
        leo.gibtLaut();
        leo.bewegung();

        System.out.println(leo.name +" "+ leo.gewicht + " "+ leo.alter);
}
 */

    }
}