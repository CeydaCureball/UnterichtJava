package Hausaufgabe_20260202;

class Kinosaal {
    private String name;
    private Sitzplatz[][] sitze;

    public Kinosaal(String name, int reihen, int spalten) {
        this.name = name;
        sitze = new Sitzplatz[reihen][spalten];

        // Alle Sitzplätze instanziieren beim Anfang
        for (int i = 0; i < reihen; i++) {
            for (int j = 0; j < spalten; j++) {
                sitze[i][j] = new Sitzplatz();
            }
        }
    }

    public void zeigeBelegung() {
        System.out.println("Belegung Saal " + name + ":");
        for (Sitzplatz[] reihe : sitze) {
            for (Sitzplatz sitz : reihe) {
                System.out.print(sitz.istBelegt() ? " ❌ " : " ⭕ ");
            }
            System.out.println();
        }
    }

    public void reserviereSitz(int reihe, int spalte) {
        if (reihe >= 0 && reihe < sitze.length && spalte >= 0 && spalte < sitze[0].length) {
            sitze[reihe][spalte].reservieren();
        } else {
            System.out.println();
            System.out.println("❌❌Ungültige Sitzplatzkoordinaten.❌❌");
        }
    }

    public String getName() {
        return name;
    }
}