package Hausaufgabe_20251127;

public class Automat {


    Slot slot1;
    Slot slot2;
    Slot slot3;
    Slot slot4;
    Slot slot5;
    Slot slot6;


    public static void main(String[] args) {


        Automat automat1 = new Automat();


        Snack snickers = new Snack("Snickers", "01-12-2029");
        Snack mars = new Snack("Mars", "215-01-2028");
        Snack twix = new Snack("Twix", "08-11-2028");
        Snack knusper = new Snack("Knusperflocken", "10-10-2027");
        Snack bountry = new Snack("Bounty", "16-08-2030","Riegel",40.5);
        Snack yumYumNudeln = new Snack("YumYum","08-02-2026","Nudeln",55.5);

        // Wir erstellen die Slots und platzieren sie in 'automat1'.

        automat1.slot1 = new Slot(10, 6, 2.50, snickers);
        automat1.slot2 = new Slot(10, 4, 2.50, mars);
        automat1.slot3 = new Slot(6, 5, 2.50, twix);
        automat1.slot4 = new Slot(8, 4, 2.50, knusper);
        automat1.slot5 = new Slot(10, 5, 2.50, bountry);
        automat1.slot6 = new Slot(6, 3, 5.50,  yumYumNudeln);


        System.out.println("--- AUTOMAT INFORMATION ---");

        automat1.slot1.infoAnzeigen();
        automat1.slot2.infoAnzeigen();
        automat1.slot3.infoAnzeigen();
        automat1.slot4.infoAnzeigen();
        automat1.slot5.infoAnzeigen();
        automat1.slot6.infoAnzeigen();

    }
}