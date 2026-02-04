package Hausaufgabe_20251202.PilatesKurs;

public class Kurs {

    public final int MAX_KAPAZITAET = 12;
    public  int aktuelleTeilnehmer;

    public Kurs(){
        this.aktuelleTeilnehmer = 0;
    }

    public boolean anmelden(){
        if(aktuelleTeilnehmer < MAX_KAPAZITAET){
            aktuelleTeilnehmer++;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean istVoll(){
        return aktuelleTeilnehmer >= MAX_KAPAZITAET;
    }

    public int getFreiPlatze(){
        return MAX_KAPAZITAET-aktuelleTeilnehmer;
    }

}
