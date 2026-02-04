package Hausaufgabe_20251127.HA;

public class Kaffeetasse {

    String farbe;
    boolean isSauber;
    String material;
    double size;

    public Kaffeetasse(String farbe, boolean isSauber, String material, double size) {
        this.farbe = farbe;
        this.isSauber = isSauber;
        this.material = material;
        this.size = size;
    }

    public static void main(String[] args) {

        Kaffeetasse espressoTasse = new Kaffeetasse("Beije", false, "Keramik",150.5);
        Kaffeetasse flatWhiteTasse = new Kaffeetasse("White", true, "Glas", 125.50);
        Kaffeetasse takeAway = new Kaffeetasse("Grün", false, "Plastik", 250);

        espressoTasse.infoAnzeigen();
        flatWhiteTasse.infoAnzeigen();
        takeAway.infoAnzeigen();
    }

    public void infoAnzeigen() {
        System.out.println("Farbe: " + this.farbe);
        System.out.println("Sauber: " + (this.isSauber ? "Sauber" : "Unsauber"));
        System.out.println("Material: " + this.material );
        System.out.println("Size: " + this.size + " ml");
        System.out.println("---");
    }
}
