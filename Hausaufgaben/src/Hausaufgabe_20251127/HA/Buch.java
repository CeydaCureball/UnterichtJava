package Hausaufgabe_20251127.HA;


public class Buch {
    String titel;
    String autor;
    int gesamtSeiten;
    String genre;

    public Buch(String titel, String autor, int gesamtSeiten, String genre) {
        this.titel = titel;
        this.autor = autor;
        this.gesamtSeiten = gesamtSeiten;
        this.genre = genre;
    }

    public static void main(String[] args) {


        Buch fantasyBuch = new Buch("Harry Potter", "J.K. Rowling", 500,"Fantasy");
        Buch dramaBuch = new Buch("Faust", "Johann Wolfgang von Goethe", 300,"Drama");
        Buch kinderBuch = new Buch("Der kleine Prinz", "Antoine de Saint-Exupéry", 96,"Kinder");

        fantasyBuch.infoAnzeigen();
        dramaBuch.infoAnzeigen();
        kinderBuch.infoAnzeigen();

    }
    public void infoAnzeigen() {
        System.out.println("Titel: " + this.titel);
        System.out.println("Autor: " + this.autor);
        System.out.println("Gesamt: " + this.gesamtSeiten);
        System.out.println("Genre: " + this.genre);
        System.out.println("---");


    }
}
