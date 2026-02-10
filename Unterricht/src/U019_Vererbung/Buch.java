package U019_Vererbung;

public class Buch extends Medium {
    private String autor;

    public Buch(String titel, String autor) {
        super(titel);
        this.autor = autor;
    }


    @Override
    public void zeigeInfo() {
        System.out.println("Buch: " + titel + " von " + autor);
    }


    public void printAutorSpezifisch() {
        System.out.println("Dieses Buch wurde von " + autor + " geschrieben.");
    }
}