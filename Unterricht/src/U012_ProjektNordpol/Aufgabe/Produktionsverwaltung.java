package U012_ProjektNordpol.Aufgabe;

public class Produktionsverwaltung {
    public static void main(String[] args) {

        int  spielzeugautos = 150;
        int  puppen = 200;
        int  buecher = 175 ;
        int ziel = 500;

        int gesamt = berechneGesamt(spielzeugautos, puppen, buecher);
        System.out.println("Gesamtzahl: " + gesamt);


        double durchschnitt = berechneDurchschnitt(gesamt, 3);
        System.out.println("Durchschnitt: " + durchschnitt);

        pruefeProduktionsziel(gesamt, ziel);

        int produktionsphase = 1;

        switch(produktionsphase){
            case 1:
                System.out.println(" Phase 1: Planung");
                break;
                 case 2:
                     System.out.println("Phase 2: Produktion läuft");
                    break;
                    case 3:
                        System.out.println("Phase 3: Qualitätskontrolle");
                        break;
                        case 4:
                            System.out.println("Phase 4: Verpackung & Versand");
                            break;

            default:
                    System.out.println("Unbekannte Phase");
        }



        Elf elfTupf = new Elf("Tupf", 3.5,"Autos");
        elfTupf.produzieren(4,elfTupf.getSpezialisierung()); // Produktion: 14
        elfTupf.gibStatus();

        Elf elfWiesel = new Elf("Wiesel", 5.0,"Puppen");
        elfWiesel.produzieren(3,elfWiesel.getSpezialisierung()); // Produktion: 15
        elfWiesel.gibStatus();

        Elf elfZipfel  = new Elf("Zipfel", 4.0, "Bucher");
        elfZipfel.produzieren(2,elfZipfel.getSpezialisierung());
        elfZipfel.gibStatus();

        Elf elfFlockchen = new Elf("Flockchen", 4.0,"Puppen");
        elfFlockchen.produzieren(3,elfFlockchen.getSpezialisierung());
        elfFlockchen.gibStatus();

        Elf.gibTeamstatistik();

        System.out.println("\n--- 2. Test: Schichtsystem (Müdigkeit & Zwangspause) ---");
        elfTupf.arbeiteSchicht(); // Schicht 1: Energie 100 -> 20 (Bonus: 4 * 8 = 32 Geschenke)
        elfTupf.arbeiteSchicht(); // Schicht 2: Energie 20 -> 0 (Achtung: Tupf schläft fast ein, aber produziert noch)
        elfTupf.produzieren(Elf.STANDART_SCHICHT_STUNDEN, elfTupf.getSpezialisierung());
        elfTupf.arbeiteSchicht(); // Schicht 3: Zwangspause aktiviert (Energie 0 -> 30)
        elfTupf.gibStatus();

    }
    public static int berechneGesamt(int autos, int puppen, int buecher){
        return autos +  puppen + buecher;
    }

    public static double  berechneDurchschnitt(int gesamt, int anzahlKategorien){
        return (double) gesamt /anzahlKategorien;
    }


    public static void pruefeProduktionsziel(int aktuelleProduktion, int ziel){
        if(aktuelleProduktion == ziel){
            System.out.println("Ziel erreicht! Die Weihnachtsproduktion läuft!");
        }
        else if(aktuelleProduktion < ziel){
            int fehlen = ziel - aktuelleProduktion;
            System.out.println("Noch " + fehlen + " Geschenke fehlen bis zum Ziel!");
        }
        else {
            int mehr = aktuelleProduktion - ziel;
            System.out.println("Ziel übertroffen! " + mehr  + " Geschenke mehr produziert!");
        }
    }
}
