package U006_OOP_1;

public class Slot
{
    public String inhalt;
    // Baustelle wie bekommen wir diese Snacks in den Slot z.B. Objekt Knusperflocken, Objekt Rittersport der Sorte SchraubeNuss


    public int kapazitaet;
    public int aktuelleMenge;
    public double preis;


    public Slot()
    {
    }

    public Slot(int kapa, int aktMenge, double pre, String inh)
    {
        this.kapazitaet = kapa;
        this.aktuelleMenge = aktMenge;
        this.preis = pre;
        this.inhalt = inh;

    }
}
