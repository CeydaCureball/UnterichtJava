package U019_Vererbung;

// Oberklasse
class Tier {
    String name;
    int alter;
    float gewicht;

    void machLaut() {
        System.out.println("Das Tier macht ein allgemeines Geräusch.");
    }
    Tier(){

    }
    Tier(String n, int a, float gew){ // Konstruktor überladung ist hier notwendig für das Zoo Beispiel mit dem Löwe und der ente
        this.name = n;
        this.alter = a;
        this.gewicht = gew;
    }
}







