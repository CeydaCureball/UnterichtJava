package U012_ProjektNordpol.Aufgabe;

public class Produktionsauftrag {

    private String typ;
    private int menge;

    public Produktionsauftrag(String typ, int menge) {
        this.typ = typ;
        this.menge = menge;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }

    public int getMenge() {
        return menge;
    }

    public void setMenge(int menge) {
        this.menge = menge;
    }
}
