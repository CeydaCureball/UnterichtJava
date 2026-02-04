package U006_OOP_1.Produkte;

public class Mars {
    String ablaufdatum;
    String art;
    String größe;

    public Mars(String ablaufdatum, String art, String größe)
    {
        this.ablaufdatum = ablaufdatum;
        this.art = art;
        this.größe = größe;
    }

    public void ShowDetails()
    {
        System.out.println("Ablaufdatum: " + ablaufdatum + " Sorte: " + art + " Größe: " + größe);
    }
}
