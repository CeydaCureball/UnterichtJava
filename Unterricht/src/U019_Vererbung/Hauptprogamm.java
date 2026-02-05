package U019_Vererbung;

public class Hauptprogamm {

    public static void main(String[] args){

        Ente quacki = new Ente("quacki", 1, 2.5f);
        quacki.gibtLaut();
        Tiger tigger = new Tiger("Tigger", 18, 300.0f);
        tigger.gibtLaut();

        Tier t1 = new Tier("Terminator", 21, 80.0f);
        t1.gibtLaut();
        t1.bewegung();

        Loewe leo = new Loewe("Leo", 12, 290.0f);
        leo.gibtLaut();
        leo.bewegung();

        System.out.println(leo.name +" "+ leo.gewicht + " "+ leo.alter);
    }
}
