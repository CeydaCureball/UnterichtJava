package U012_ProjektNordpol.Aufgabe;

public class Elftest {

    public static void main(String[] args) {

                System.out.println("=== TEST START: Nordpol-Produktion  ===");

                Elf tupf = new Elf("Tupf", 4.0, "Autos");

                /*
                // 2. Test: Schichtsystem, Müdigkeit und Pause
                System.out.println("--- 2. Test: Schichtsystem (Müdigkeit & Zwangspause) ---");

                // Tupf arbeitet 3 Schichten (Energie sinkt um 80, dann Zwangspause +30)
                tupf.arbeiteSchicht(); // Schicht 1: Energie 100 -> 20 (Bonus: 4 * 8 = 32 Geschenke)
                tupf.arbeiteSchicht(); // Schicht 2: Energie 20 -> 0 (Tupf schläft fast ein, aber produziert noch)

                // Tupf versucht zu produzieren, während Energie 0 ist
                tupf.produzieren(1); // Sollte Produktion verweigern!

                tupf.arbeiteSchicht(); // Schicht 3: Zwangspause aktiviert (Energie 0 -> 30)
                tupf.gibStatus();

                /*

                // 3. Test: Produktivitätshalbierung (Energie < 20)
                System.out.println("--- 3. Test: Produktivitätshalbierung (Energie < 20) ---");
                 Elf zipfel = new Elf("Zipfel", 5.0, "Puppen");
                // Zipfel hat Energie 100. Er soll so arbeiten, dass er unter 20 fällt
                // 100 / 10 = 10 Stunden bis 0. 8 Stunden bis 20.
                zipfel.produzieren(8); // Energie 100 -> 20. Produktion: 5.0 * 8 = 40 Geschenke

                // Nächste Arbeit (Energie 20 -> 10). Sollte halbiert produzieren!
                System.out.println("-- Halbierungsversuch ---");
                // Normalproduktion wäre 5.0 * 2 = 10 Geschenke
                // Halbierte Produktion sollte 2.5 * 2 = 5 Geschenke sein
                zipfel.produzieren(2);
                // Jetzt Energie: 20 - 20 = 0. Aber Produktion war nur 5 Geschenke! (Korrekte Logik)

                zipfel.gibStatus();


                System.out.println("--- 4. Test: Effizienz-Bonus und Kekse ---");


                tupf.kekseEssen(); // Energie 30 -> 80
                tupf.produzieren(3);

                System.out.println("--- Bonus-Aktivierung ---");
                tupf.produzieren(2); // Jetzt sollte der Bonus im Output erscheinen
                tupf.gibStatus();
           5. Bonus 3:


                tupf.bewerten(10);
                tupf.bewerten(9);
                tupf.gibDurchschnittsqualitaet();

        /* // 6.Bonus 4:
                System.out.println("=== SICHERHEITS- UND QUALITÄTSTEST ===");
                Elf meister = new Elf("Glitzer", 7.0, "Bücher");

                meister.bewerten(10);
                meister.bewerten(9);
                meister.gibDurchschnittsqualitaet();

                Elf grinch = new Elf("Saboteur", 5.0, "Steine");
                grinch.produzieren(1);


                //Bonus 6:

                Produktionsauftrag autoAuftrag = new Produktionsauftrag("Autos", 50);

                Elf flöckchen = new Elf("Flöckchen", 4.0, "Autos");

                System.out.println("Start-" + autoAuftrag.getMenge() + " " + autoAuftrag.getTyp());
                System.out.println("------------------------------------");

                int runden = 1;
                while (autoAuftrag.getMenge() > 0) {
                    System.out.println("--- Runde " + runden + " ---");
                    flöckchen.bearbeiteAuftrag(autoAuftrag);
                    runden++;
                    if (flöckchen.getEnergie() < 20) break;
                }

                System.out.println("\n------------------------------------");

                flöckchen.gibStatus();


                System.out.println("--- 5. Finaler Team-Status ---");
                Elf.gibTeamstatistik();

                 // 7. Bonus historie:
        */

/*
                Elf floeckchen = new Elf("Flöckchen", 5.0, "Autos");
                Produktionsauftrag auftrag = new Produktionsauftrag("Autos", 100);

                // Auftrag so lange bearbeiten, bis fertig
                while (auftrag.getMenge() > 0) {
                    floeckchen.bearbeiteAuftrag(auftrag);


                }
                floeckchen.sicherheitsueberpruefung();
                floeckchen.gibAchievements();
                floeckchen.tagesabschluss();

                */
                tupf.produzieren(7, "Autos");
                tupf.produzieren(1, "Puppen");
                tupf.gibStatus();

                System.out.println("=== TEST ENDE ===");

    }
}
