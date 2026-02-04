package U019_Vererbung;

public class Tier {
    String name;
    int alter; // ganze jahre
    float gewicht;

    public void gibtLaut(){
        System.out.println("Das Tier macht einen Laut");
    }

    public void bewegung(){
        System.out.println("Das Tier bewegt sich!");
    }

    Tier(String n, int a, float gewicht){
        this.name = n;
        this.alter = a;
        this.gewicht = gewicht;
    }
}
