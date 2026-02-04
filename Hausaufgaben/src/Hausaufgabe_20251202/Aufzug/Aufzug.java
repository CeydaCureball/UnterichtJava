package Hausaufgabe_20251202.Aufzug;

public class Aufzug{

    private Etage aktuelleEtage;
    private final int MIN_ETAGE = 0;
    private final int MAX_ETAGE = 5;


    public Aufzug() {
        this.aktuelleEtage = new Etage(0); // Aufzug startet in Etage 0
    }
    public void fahreZu(Etage zielEtage) {
        int zielNummer = zielEtage.getStockwert();


        while (aktuelleEtage.getStockwert() != zielNummer) {
            if (aktuelleEtage.getStockwert() < zielNummer) {
                aktuelleEtage = new Etage(aktuelleEtage.getStockwert() + 1);
            } else {
                aktuelleEtage = new Etage(aktuelleEtage.getStockwert() - 1);
            }
        }

        System.out.println("Aufzug hat Etage " + zielNummer + " erreicht.");
    }

    public int getAktuelleEtage() {
        return aktuelleEtage.getStockwert();
    }

    public boolean istGueltigeEtage(int etage) {
        return etage >= MIN_ETAGE && etage <= MAX_ETAGE;
    }
}