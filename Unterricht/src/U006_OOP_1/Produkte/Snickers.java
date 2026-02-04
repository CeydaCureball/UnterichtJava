package U006_OOP_1.Produkte;

public class Snickers {

    String ablaufdatum;
    String art;

    public Snickers(String abldatum, String art)
    {
        ablaufdatum = abldatum;
        this.art = art;
    }

    public void ShowDetails()
    {
        System.out.println("Ablaufdatum: " + ablaufdatum + " Sorte: " + art);
    }

}
