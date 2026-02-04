package U012_ProjektNordpol.Aufgabe;

import java.util.ArrayList;

public class Elf {
    //OBJEKTVARIABLEN
    private String name;
    private double produktivitaet ;
    private int produzierteGeschenke ;
    //KLASSENVARIABLEN
    private static int gesamtElfen = 0; //
    private static int gesamtGeschenkeAllerElfen= 0;

    // BONUS I: Spezialisierung und Schicht-System
    private String spezialisierung;
    private int schichtZaehler;

    //Bonusaufgabe
    private int energie;
    private int qualitaetspunkte;
    private int bewertetGeschenke;
    private boolean istVerdaechtig = false;
    private int sabotageVersuche;
    private ArrayList<String> produktionsHistorie;
    private int tagesProduktion;
    private int tagesStunden;


    //Enums

    private ArrayList<Achievement> achievements;
    private int perfekteGeschenkeZaehler;
    private int ununterbrocheneStunden;
    private int bewerteteGeschenkeBeiMeisterCheck;

    static final int STANDART_SCHICHT_STUNDEN = 8;



    public Elf(String name, double produktivitaet,String spezialisierung) {
        this.name = name;
        this.produktivitaet = produktivitaet;
        this.produzierteGeschenke = 0 ;

        Elf.gesamtElfen++;

        this.spezialisierung = spezialisierung;
        this.schichtZaehler = 0;
        this.energie = 100;

        this.bewertetGeschenke = 0;
        this.qualitaetspunkte = 0;
        this.istVerdaechtig = false;
        this.sabotageVersuche = 0;

        String nameLower = name.toLowerCase(); //Bonus4
        if (nameLower.contains("grinch") || nameLower.contains("saboteur") || nameLower.contains("böse")) {
            this.istVerdaechtig = true;
            System.out.println(" ACHTUNG: Der Name " + name + " ist verdächtig! Automatische Überwachung aktiviert.");
        }

        this.achievements = new ArrayList<>();
        this.perfekteGeschenkeZaehler = 0;
        this.ununterbrocheneStunden = 0;
        this.bewerteteGeschenkeBeiMeisterCheck = 0;
        this.produktionsHistorie = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getProduktivitaet() {
        return produktivitaet;
    }

    public void setProduktivitaet(double neueProduktivitaet) {
       if(neueProduktivitaet >= 0 && neueProduktivitaet <= 10) {
           if(neueProduktivitaet < 0.5){
               this.sabotageVersuche++; //Bonus4
               if (this.sabotageVersuche >= 3) {
                   this.istVerdaechtig = true;
                   System.out.println("SICHERHEITSALARM! " + this.name + " verhält sich verdächtig und wird GESPERRT!");
               }
           }
           this.produktivitaet = neueProduktivitaet;
           System.out.println("Produktivität von " + this.name +
                   " erfolgreich auf " + neueProduktivitaet + " aktualisiert.");
       }
       else
           System.out.println("SABOTAGE-VERSUCH ABGEWEHRT! Grinch wollte " + this.name +
               " Produktivität auf " + neueProduktivitaet +
               " setzen. Erlaubter Bereich: 0 bis 10.");


    }

    public int getProduzierteGeschenke() {
        return produzierteGeschenke;
    }

    public void setProduzierteGeschenke(int produzierteGeschenke) {
        this.produzierteGeschenke = produzierteGeschenke;
    }


    public static void setGesamtElfen(int gesamtElfen) {
        Elf.gesamtElfen = gesamtElfen;
    }

    public static int getGesamtGeschenkeAllerElfen() {
        return gesamtGeschenkeAllerElfen;
    }

    public static void setGesamtGeschenkeAllerElfen(int gesamtGeschenkeAllerElfen) {
        Elf.gesamtGeschenkeAllerElfen = gesamtGeschenkeAllerElfen;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
    }

    public String getSpezialisierung() {
        return spezialisierung;
    }

    public void setSpezialisierung(String spezialisierung) {
        this.spezialisierung = spezialisierung;
    }


    private boolean pruefeArbeitsfaehigkeit() {
        if (this.istVerdaechtig) {
            System.out.println(this.name + " wurde vom Sicherheitsdienst gesperrt!");
            return false;
        }
        if (this.energie <= 0) {
            System.out.println(this.name + " ist zu müde zum Arbeiten!"); //Bonus1
            return false;
        }
        return true;
    }

    private int berechneGeschenkeAnzahl(int stunden, String geschenktyp) {//Bonus8
        double faktor = 1.0;
        switch (geschenktyp.toLowerCase()) {
            case "autos":  faktor = 1.0; break;
            case "puppen": faktor = 0.8; break;
            case "bücher": faktor = 1.1; break;
            default:
                System.out.println("Unbekannter Geschenktyp: " + geschenktyp);
                return -1;
        }

        double aktuelleProduktivitaet = this.produktivitaet;

        // Erschöpfungs-Check
        if (this.energie - (stunden * 10) < 20) {
            aktuelleProduktivitaet /= 2.0;
            System.out.println(this.name + " ist erschöpft! Produktivität halbiert.");
        }

        // Bonus1-Effizienz-Bonus
        if (this.produzierteGeschenke > 50) {
            aktuelleProduktivitaet *= 1.10;
        }

        return (int) Math.round(aktuelleProduktivitaet * faktor * stunden);
    }
    public void produzieren(int stunden, String geschenktyp) {

        if (!pruefeArbeitsfaehigkeit()) return;

        int neueGeschenke = berechneGeschenkeAnzahl(stunden, geschenktyp);
        if (neueGeschenke < 0) return;


        this.ununterbrocheneStunden += stunden;
        this.energie -= (stunden * 10);

        if (this.energie < 0) this.energie = 0;

        //Qualität abhängig von Energie
        this.bewertenZufaellig();

        this.produzierteGeschenke += neueGeschenke;
        Elf.gesamtGeschenkeAllerElfen += neueGeschenke;

        this.tagesProduktion += neueGeschenke;
        this.tagesStunden += stunden;

        System.out.println(this.name + " hat " +  this.produzierteGeschenke + " " + geschenktyp + " produziert!");
        this.produktionsHistorie.add(stunden + "h " + geschenktyp + " – " +  neueGeschenke + " Stück");

        this.pruefeAchievements();
    }

    public void gibStatus(){
        System.out.println("Elf " + this.name + ": " + this.produzierteGeschenke +
                " Geschenke (Produktivität: " + this.produktivitaet + "/h)");
    }

    public static void gibTeamstatistik(){ //Kann ohne die Erstellung eines Elfen-Objekts aufgerufen werden
        System.out.println("--- TEAM-STATUS ---");
        System.out.println("Teamstatistik: " +  gesamtElfen  + " Elfen haben insgesamt " + gesamtGeschenkeAllerElfen+ " Geschenke produziert!");
        System.out.println("------------------------------------");

    }

    public void pauseMachen() {//Bonus1
        this.energie += 30;
        if (this.energie > 100) {
            this.energie = 100;
        }

        this.ununterbrocheneStunden = 0;
        System.out.println( this.name + " hat eine kurze Pause gemacht. Energie: " + this.energie);
    }

    public void kekseEssen(){//Bonus1
        this.energie += 50;
        if (this.energie > 100) {
            this.energie = 100;
        }
        this.ununterbrocheneStunden = 0;
        System.out.println(this.name + " hat Kekse gegessen und ist wieder fit! Energie: " + this.energie);
    }

    public void arbeiteSchicht() {//Bonus1
        System.out.println("--- Schichtstart: " + this.name + " ---");

        this.produzieren(STANDART_SCHICHT_STUNDEN,this.spezialisierung);
        this.schichtZaehler++;


        if (this.schichtZaehler % 3 == 0) { //3 Schichten -> eine pause
            System.out.println(this.name + " hat 3 Schichten gearbeitet. Zwangspause!");
            this.pauseMachen();
        }
        System.out.println("--- Schichtende ---");
    }

    public void bewertenZufaellig() { //Bonus3
        int maxSterne = getMaxSterne();
        int sterne = (int)(Math.random() * maxSterne) + 1;

        this.qualitaetspunkte += sterne;
        this.bewertetGeschenke++;

        if (sterne == 10) {
            this.perfekteGeschenkeZaehler++;
        }

        System.out.println("--- Bewerten: " + this.name +
                " mit " + sterne + " Sternen (Energie: " + this.energie + ") ---");

        this.pruefeAchievements();
    }

    public double gibDurchschnittsqualitaet(){//Bonus3
        double durchschnitt = (double) this.qualitaetspunkte / this.bewertetGeschenke;

        if (this.bewertetGeschenke == 0) {
            System.out.println("Noch keine Bewertungen vorhanden.");
            return 0.0;
        }

        if (durchschnitt < 5.0) {
            System.out.println( this.name + " braucht Nachschulung! ");
        } else if (durchschnitt >= 9.0) {
            System.out.println( this.name + " ist ein Meister-Elf! ");
        } else {
            System.out.println( this.name + " hat eine solide Qualität.");
        }
        return durchschnitt;
    }

    public int getMaxSterne() { //Bonus3
        if (this.energie < 30) {
            System.out.println( this.name + " ist zu müde für hohe Qualität. Max 5 Sterne!");
            return 5;
        } else {
            return 10;
        }
    }

    public void sicherheitsueberpruefung() {//Bonus4
        /*Die Sicherheitsüberprüfung analysiert Produktivität, Qualitätsdurchschnitt, Energieverhalten
         und frühere Sabotageversuche,
         um auffällige Elfen zu identifizieren.“*/

        boolean auffaellig = false;
        double qualitaet = this.gibDurchschnittsqualitaet();

        System.out.println("--- Sicherheitsüberprüfung für " + this.name + " ---");

        if (this.produktivitaet < 0.5) {
            System.out.println("Produktivität zu niedrig (" + this.produktivitaet + ")");
            auffaellig = true;
        }


        if (this.bewertetGeschenke > 0 && qualitaet < 3.0) {
            System.out.println("Qualität: Der Durchschnitt liegt bei " + String.format("%.2f", qualitaet) + ".");
            auffaellig = true;
        }


        if (this.energie == 100 && this.sabotageVersuche > 0) {
            System.out.println("Energie unnatürlich hoch (100) trotz früherer Sabotageversuche.");
            auffaellig = true;
        }

        if (this.istVerdaechtig) {
            System.out.println("Elf ist bereits offiziell GESPERRT.");
        }

        if (auffaellig || this.istVerdaechtig) {
            System.out.println( this.name + " steht unter Beobachtung.");
        } else {
            System.out.println( this.name + " ist vertrauenswürdig.");
        }


    }
    public void gibAchievements() {
        System.out.println(" ACHIEVEMENTS von " + this.name);
        if (this.achievements.isEmpty()) {
            System.out.println("Noch keine Abzeichen freigeschaltet.");
        } else {
            for (Achievement a : this.achievements) {
                System.out.println("   -> " + a);
            }
        }
        System.out.println("----------");
    }

    public void pruefeAchievements() {//Bonus5

        if (this.produzierteGeschenke > 0 && !this.achievements.contains(Achievement.NEULING)) {
            this.achievements.add(Achievement.NEULING);
            System.out.println( this.name + " hat Achievement freigeschaltet: NEULING!");
        }


        if (this.produzierteGeschenke >= 100 && !this.achievements.contains(Achievement.FLEISSIG)) {
            this.achievements.add(Achievement.FLEISSIG);
            System.out.println( this.name + " hat Achievement freigeschaltet: FLEISSIG!");
        }


        if (this.perfekteGeschenkeZaehler >= 10 && !this.achievements.contains(Achievement.PERFEKTIONIST)) {
            this.achievements.add(Achievement.PERFEKTIONIST);
            System.out.println( this.name + " hat Achievement freigeschaltet: PERFEKTIONIST!");
        }


        if (this.ununterbrocheneStunden >= 50 && !this.achievements.contains(Achievement.MARATHONELF)) {
            this.achievements.add(Achievement.MARATHONELF);
            System.out.println( this.name + " hat Achievement freigeschaltet: MARATHONELF!");
        }

        if (this.bewertetGeschenke >= 50 && !this.achievements.contains(Achievement.QUALITAETSMEISTER)) {
            double durchschnitt = (double) this.qualitaetspunkte / this.bewertetGeschenke;

            if (durchschnitt >= 9.0) {
                this.achievements.add(Achievement.QUALITAETSMEISTER);
                System.out.println( this.name + " hat Achievement freigeschaltet: QUALITAETSMEISTER!");
            }
        }

    }

    public void bearbeiteAuftrag(Produktionsauftrag auftrag){//Bonus6
        System.out.println(this.name + " bearbeitet Auftrag: " +  auftrag.getMenge() + auftrag.getTyp());

        int geschenkeVorher = this.produzierteGeschenke;
        this.produzieren(STANDART_SCHICHT_STUNDEN, auftrag.getTyp());
        int produzierteMengeInDieserRunde = this.produzierteGeschenke - geschenkeVorher;

        int neueRestMenge = auftrag.getMenge() - produzierteMengeInDieserRunde;

        if (neueRestMenge < 0) neueRestMenge = 0;

        auftrag.setMenge(neueRestMenge);

        System.out.println("Restmenge im Auftrag: " + auftrag.getMenge());

        if (auftrag.getMenge() == 0) {
            System.out.println("Auftrag abgeschlossen!");
        }
    }

    public void zeigeProduktionsHistorie(){ //Bonus7
        System.out.println("---  Produktions-Logbuch --- ");
        for (int i = 0; i < this.produktionsHistorie.size(); i++) {
            System.out.println((i + 1) + ". " + this.produktionsHistorie.get(i));
        }

        System.out.println("------------------------------------");
        System.out.println("Gesamtanzahl der Aktionen: " + this.produktionsHistorie.size());

    }
    public void tagesabschluss() {//Bonus9
        System.out.println("TAGESABSCHLUSS FÜR " + this.name.toUpperCase() + " ---");

        System.out.println("Heutige Produktion: " + this.tagesProduktion + " Geschenke");

        if (this.tagesStunden > 0) {
            double schnitt = (double) this.tagesProduktion / this.tagesStunden;
            System.out.println("Durchschnittliche Produktion pro Stunde: " + String.format("%.2f", schnitt));
        } else {
            System.out.println("Heute wurde nicht gearbeitet.");
        }

        this.tagesProduktion = 0;
        this.tagesStunden = 0;

        //sicherheitsueberpruefung();

        System.out.println("Tageswerte wurden zurückgesetzt. Bereit für morgen!");
        System.out.println("----------------------------------------------");
    }
}
