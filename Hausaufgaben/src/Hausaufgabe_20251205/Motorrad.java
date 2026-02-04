package Hausaufgabe_20251205;


public class Motorrad {

    private String Marke;
    private String Farbe;
    private int Jahr;
    private int Gang;


    public Motorrad(String Marke, String Farbe, int Jahr, int Gang) {
        this.Marke = Marke;
        this.Farbe = Farbe;
        this.Jahr = Jahr;
        this.Gang = Gang;
    }

    public void infoMotorrad(){
        System.out.println("Marke: " + Marke + " Farbe: "  + Farbe + " Jahr: " + Jahr + " Gang: " + Gang);
    }
}

