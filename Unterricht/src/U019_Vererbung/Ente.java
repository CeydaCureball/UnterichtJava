package U019_Vererbung;

public class Ente {
    String name;
    int alter; // ganze jahre
    float gewicht;

    public void gibtLaut(){
        System.out.println("Die Ente quackt!");
    }

    public void bewegung(){
        System.out.println("Der Ente bewegt sich!");
    }

    Ente(String n, int a, float gewicht){
        this.name = n;
        this.alter = a;
        this.gewicht = gewicht;
    }
}
