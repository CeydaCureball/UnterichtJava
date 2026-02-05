package U019_Vererbung;

public class Tiger {
    String name;
    int alter; // ganze jahre
    float gewicht;

    public void gibtLaut(){
        System.out.println("Der Tiger miaut!");
    }
    public void bewegung(){
        System.out.println("Der Tiger bewegt sich!");
    }

    Tiger(String n, int a, float gewicht){
        this.name = n;
        this.alter = a;
        this.gewicht = gewicht;
    }
}
