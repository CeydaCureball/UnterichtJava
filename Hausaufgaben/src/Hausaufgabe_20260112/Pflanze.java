package Hausaufgabe_20260112;

public class Pflanze {
    String name;
    boolean verwelkt;

    public Pflanze(String name, boolean verwelkt) {
        this.name = name;
        this.verwelkt = verwelkt;
    }

    public boolean isVerwelkt() {
        return verwelkt;
    }

    @Override
    public String toString() {
        return name + (verwelkt ? " (verwelkt)" : " (gesund)");
    }
}
