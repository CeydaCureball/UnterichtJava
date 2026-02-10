package U019_Vererbung;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Karışık medyalar için ArrayList oluşturma
        ArrayList<Medium> medienListe = new ArrayList<>();

        medienListe.add(new Buch("Java Übungen", "Max Schmidt"));
        medienListe.add(new Zeitschrift("Tech Today", 45));
        medienListe.add(new Buch("Der Programmierer", "Anna Weber"));

        for (Medium m : medienListe) {
            // Nesnenin bir Kitap (Buch) olup olmadığını kontrol etme
            if (m instanceof Buch) {
                // Downcasting işlemi
                Buch b = (Buch) m;
                b.printAutorSpezifisch();
            }

            // Polimorfik metot çağrısı
            m.zeigeInfo();
            System.out.println("-------------------------");
        }
    }
}