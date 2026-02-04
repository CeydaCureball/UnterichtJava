package U004_Snackautomat;

import U004_Snackautomat.Produkte.Snickers;

import java.util.ArrayList;
import java.util.Scanner;

public class SnackAutomat
{
    // Slots im Automaten
    Slot slot1;
    Slot slot2;
    Slot slot3;

    // TODO: Konstruktor implementieren (Slots zuweisen)
    SnackAutomat(Slot slot1)
    {
        // TODO: Übergabeparameter den Klassenvariablen zuweisen

        this.slot1 = slot1;
        this.slot2 = slot2;
        this.slot3 = slot3;
    }

    // TODO: Methode "StartMenu" einbauen, die ein Konsolenmenü startet
    public void startMenu()
    {
        System.out.println("*--- Welcome to the Snackautomat ---*");
        System.out.println(" Press 1 to show product     [1] ");
        System.out.println(" Press 2 to take one product [2] ");
        System.out.println(" Press 3 to refill all Slots [3] ");
        System.out.println(" Press 4 to add one Product  [4] ");
        System.out.println(" Press 0 to exit             [0] ");

    }

    // TODO: Methode "ShowAllSlots" einbauen
    public void showAllSlots()
    {
        if (slot1 != null) slot1.printInfo();
        if (slot2 != null) slot2.printInfo();
        if (slot3 != null) slot3.printInfo();
    }


    // TODO: Methode "GetProductFromSlot(int slotNummer)" einbauen
    public void getProductFromSlot(int slotNummer)
    {
        Slot selectedSlot = null;

        if (slotNummer == 1) selectedSlot = slot1;
        else if (slotNummer == 2) selectedSlot = slot2;
        else if (slotNummer == 3) selectedSlot = slot3;

        if (selectedSlot == null) {
            System.out.println("!");
            return;
        }

        if (selectedSlot.getAktuelleMenge() == 0) {
            System.out.println("Slot leer!");
            return;
        }

        selectedSlot.getInhalt().remove(0);
        selectedSlot.setAktuelleMenge(selectedSlot.getAktuelleMenge() - 1);

    }


    // TODO: Eine Methode schreiben, die alle Slots in ein Array oder eine Liste packt
    public ArrayList<Slot> fillSlotWithProducts()
    {
        ArrayList<Slot> slots = new ArrayList<>();
        slots.add(slot1);
        slots.add(slot2);
        slots.add(slot3);

        for (Slot s : slots)
        {
            if (s.getAktuelleMenge() == 0)
            {
                for (int i = 0; i < s.getKapazitaet(); i++)
                {
                    s.getInhalt().add(new Snickers("AUTO", (float) s.getPreis()));
                }
                s.setAktuelleMenge(s.getKapazitaet());
            }
        }
        return slots;

    }

    // TODO: Methode "CountProducts" einbauen
    public void fillSlot(Slot slot)
    {
        if (slot.getAktuelleMenge() == 0)
        {
            ArrayList<Snickers> neu = new ArrayList<>();

            for (int i = 0; i < slot.getKapazitaet(); i++)
                neu.add(new Snickers("SN-" + i, 2.90f));

            slot.setInhalt(neu);
            slot.setAktuelleMenge(slot.getKapazitaet());
        }
    }


    // TODO: Methode "IsEmpty" für den gesamten Automaten
    // Prüfen, ob in allen Slots Menge == 0 ist
    public boolean isEmpty()
    {
        return slot1.getAktuelleMenge() == 0 &&
                slot2.getAktuelleMenge() == 0 &&
                slot3.getAktuelleMenge() == 0;
    }

    public static void main(String[] args)
    {
        // TODO erstelle eine ArrayList mit 5 Snickers Objekten, verwende dafür eine for-Schleife und übergebe sie dem SnackAutomaten (inhalt)

        ArrayList<Snickers> inhalt = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            inhalt.add(new Snickers("ID-" + i, 2.90f));
        }
        SnackAutomat automat1 = new SnackAutomat(new Slot(1, 10, 0, 2.90, inhalt));
        Scanner scanner = new Scanner(System.in);

        automat1.startMenu();

        int benutzereingabe;
        boolean exit = false;
        // solange exit false ist läuft die Schleife -> wenn exit true ist wird die Schleife beendet
        while (!exit) {

            System.out.print("Gib eine Zahl ein: ");
            // der Scanner wartet auf eine Benutzereingabe
            benutzereingabe = scanner.nextInt();

            System.out.println("Der Benutzer hat eine Zahl eingegeben: " + benutzereingabe);

            // wir prüfen die Benutzereingabe und entscheiden was passieren soll
            switch (benutzereingabe) {
                case 0:
                    // das ist unsere Abbruchbedienung
                    exit = true;
                    break;
                case 1:
                    // TODO entwickle eine Methode, welche für jedes Snicker in der ArrayList printInfo() aufruft
                    for (Snickers s : inhalt) {
                        s.printInfo();
                    }
                    break;
                case 2:
                    // TODO rufe hier die passende Methode auf, welche zu dem Menü Punkt 2 passt
                    automat1.getProductFromSlot(1);
                    break;
                case 3:
                    System.out.println("Refill-Funktion wurde aufgerufen.");
                    automat1.fillSlotWithProducts();
                    break;
                case 4:
                    automat1.slot1.getInhalt().add(new Snickers("NEW", 2.90f));
                    automat1.slot1.setAktuelleMenge(automat1.slot1.getAktuelleMenge() + 1);
                    System.out.println("Ein Snickers wurde hinzugefügt.");
                    break;

            }
        }




    }

    // TODO: Methode schreiben, welche automatisch Slots per Schleife initialisiert
    public static ArrayList<Slot> createSlotsAutomatically(int slotCount, int kapazitaet, double preis) {

        ArrayList<Slot> slotListe = new ArrayList<>();

        for (int i = 1; i <= slotCount; i++) {

            ArrayList<Snickers> produkte = new ArrayList<>();

            for (int j = 0; j < kapazitaet; j++) {
                produkte.add(new Snickers("AUTO-" + i + "-" + j, (float) preis));
            }


            Slot slot = new Slot(
                    i,
                    kapazitaet,
                    produkte.size(),
                    preis,
                    produkte
            );
            System.out.println("Slot " + i + " wurde automatisch erstellt und befüllt.");

            slotListe.add(slot);
        }

        return slotListe;
    }
    // TODO: optional: Methode um ein neues Produkt in einen Slot nachzufüllen
    public void addOneProductToSlot(int slotNummer)
    {

        ArrayList<Slot> slots = new ArrayList<>();


        if (slotNummer < 1 || slotNummer > slots.size()) {
            System.out.println("Ungültige slot No!");
            return;
        }

        Slot slot = slots.get(slotNummer - 1);

        if (slot.getAktuelleMenge() >= slot.getKapazitaet()) {
            System.out.println("Der Slot ist bereits komplett voll!");
            return;
        }

        Snickers neu = new Snickers("ADD-" + System.currentTimeMillis(), (float) slot.getPreis());

        slot.getInhalt().add(neu);


        slot.setAktuelleMenge(slot.getAktuelleMenge() + 1);

        System.out.println("Ein neues Produkt wurde in Slot " + slotNummer + " hinzugefügt.");
    }


}
