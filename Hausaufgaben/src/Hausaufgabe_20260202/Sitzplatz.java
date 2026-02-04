package Hausaufgabe_20260202;

class Sitzplatz {
    private boolean istBelegt;

    public Sitzplatz() {
        this.istBelegt = false;
    }

    public void reservieren() {
        if (!istBelegt) {
            istBelegt = true;
            System.out.println("✅ Sitzplatz erfolgreich reserviert. ✅ ");
        } else {
            System.out.println("❌Sitzplatz ist bereits belegt.❌");
        }
    }

    public boolean istBelegt() {
        return istBelegt;
    }
}