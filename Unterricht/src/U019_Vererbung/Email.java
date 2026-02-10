package U019_Vererbung;

public class Email extends Nachricht{
    protected String empfaengerEmail;
    protected String betreff;

    Email(String t, String empf, String bet){
        super(t);
        this.empfaengerEmail = empf;
        this.betreff = bet;
    }
@Override
    public void senden(){
        System.out.println("Nachricht: "+txt+ " Betreff: "+betreff+ " Empfänger: " +empfaengerEmail);
    }
}
