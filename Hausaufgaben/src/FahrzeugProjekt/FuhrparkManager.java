package FahrzeugProjekt;

import java.util.ArrayList;
import java.util.List;

public class FuhrparkManager {

    private List<Fahrzeug> fahrzeuge;
    public FuhrparkManager() {
        fahrzeuge = new ArrayList<>();

        // Mindestens ein Objekt jeder Fahrzeugklasse
        fahrzeuge.add(new Auto());
        fahrzeuge.add(new Boot());
        fahrzeuge.add(new Fahrrad());
        fahrzeuge.add(new Flugzeug());
    }
    public void tankeAlleFahrzeuge() {
        for (Fahrzeug f : fahrzeuge) {
             //f.tanken(); weil tanken() nicht in Fahrzeug existiert.
        }
    }

    public void vorbereiteFuhrpark() {

        for (Fahrzeug f : fahrzeuge) {

            // Polymorphie: richtige starten()-Methode wird automatisch aufgerufen
            f.starten();

            // instanceof prüfen, BEVOR gecastet wird
            if (f instanceof Auto) {
                // Cast nötig, weil tanken() nicht in Fahrzeug existiert
                ((Auto) f).tanken();

            } else if (f instanceof Boot) {
                // Cast nötig, um auf Boot-spezifische Methode zuzugreifen
                ((Boot) f).tanken();

            } else if (f instanceof Fahrrad) {
                // Fahrrad hat kein tanken(), sondern ketteÖlen()
                ((Fahrrad) f).ketteÖlen();

            } else if (f instanceof Flugzeug) {
                // Flugzeug-spezifische Methode
                ((Flugzeug) f).flughöheAnpassen();
            }
        }
    }
}



