package U012_ProjektNordpol.Aufgabe;

import java.util.ArrayList;
import java.util.List;

public class Oberelf { //Bonus2
    private String name;
    private List<Elf> team; // Deklaration
    private int energie;

    private static final int ENERGIE_VERLUST_PRO_TEAM_STUNDE = 2;



    public Oberelf(String name) {
        this.name = name;
        this.team = new ArrayList<>();
        this.energie = 100;
    }

    public void teamHinzufuegen(Elf elf) {
         this.team.add(elf);
         System.out.println( this.name + " hat " + elf.getName() + " in das Team aufgenommen.");

    }
    public void  teamProduzieren(int stunden){
        if (this.energie <= 0) {
            System.out.println(this.name + " ist zu müde zum Koordinieren!");
            return;
        }
        int teamGesamtVorher = Elf.getGesamtGeschenkeAllerElfen();
        int gesamtEnergieVerlust = this.team.size() * stunden * ENERGIE_VERLUST_PRO_TEAM_STUNDE;
        this.energie -= gesamtEnergieVerlust;

        if (this.energie < 0) {
            this.energie = 0;
        }

        for (Elf elf : team) {
            elf.produzieren(stunden,"Autos");
        }

        int sitzungProduziert = Elf.getGesamtGeschenkeAllerElfen() - teamGesamtVorher;

        System.out.println("Team von " + this.name +
                " hat insgesamt (in dieser Sitzung) " + sitzungProduziert +
                " Geschenke produziert!");
        System.out.println("Status " + this.name + ": Energie: " + this.energie + " (Größe: " + this.team.size() + ")");
    }

    public void motivieren() {
        double motivationsBonus = 1.5;
        for (Elf elf : team) {
            double neueProduktivitaet = elf.getProduktivitaet() + 1.5;
            elf.setProduktivitaet(neueProduktivitaet);
        }
        System.out.println( this.name + " motiviert das Team! +1.5 Produktivität für alle Team-Mitglieder!");
    }

    public int getEnergie() {
        return energie;
    }
    public void pauseMachen() {
        this.energie += 30;
        if (this.energie > 100) {
            this.energie = 100;
        }
        System.out.println( this.name + " (Oberelf) hat Pause gemacht. Energie: " + this.energie);
    }
}


