package U009_Arrays.ArrayVertiefung;

public class Auto {
    // ps, preis, marke, modell
    private int ps;
    private float preis;
    private String marke;
    private String modell;

    // Konstruktor
    public Auto(String marke, String modell, int ps, float preis) {
        this.marke = marke;
        this.modell = modell;
        this.ps = ps;
        this.preis = preis;
    }

    public void printInfo() {
        System.out.println("Auto Marke: " + marke + " Modell: " + modell + " PS: " + ps + " Preis: " + preis + "€");
    }
}
