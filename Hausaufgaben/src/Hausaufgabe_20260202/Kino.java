package Hausaufgabe_20260202;

import java.util.ArrayList;
import java.util.List;

class Kino {
    private String name;
    private List<Kinosaal> saele;

    public Kino(String name) {
        this.name = name;
        this.saele = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Kinosaal> getSaele() {
        return saele;
    }

    public void addSaal(Kinosaal saal) {
        saele.add(saal);
    }


    public Kinosaal reserviereSitz(String saalName, int reihe, int spalte) {
        for (Kinosaal saal : saele) {
            if (saal.getName().trim().equalsIgnoreCase(saalName)) {
                saal.reserviereSitz(reihe, spalte);
                return saal; // zurück geben  zum reservierten Saal
            }
        }
        System.out.println("Saal nicht gefunden.");
        return null; // Gibt null zurück, falls Saal nicht gefunden wird.
    }

    public void zeigeAlleSaale(){
        System.out.println(" **** Alle Saale **** ");

        for (Kinosaal saal : getSaele()) {
            saal.zeigeBelegung();
        }
    }
}