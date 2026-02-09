package U019_Vererbung;

public class Nachricht{
    protected String txt;

    Nachricht(String t){
        this.txt = t;
    }
    public void senden(){
        System.out.println("Nachricht: "+txt);
    }

}
