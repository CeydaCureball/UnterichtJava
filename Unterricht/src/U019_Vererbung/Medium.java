package U019_Vererbung;

public class Medium {
    protected String titel;


    public Medium(String titel) {
        this.titel = titel;
    }

    public void zeigeInfo() {
        System.out.println("Medium: " + titel);
    }

    @Override
    public String toString() {
        return "Medium: " + titel;
    }
}