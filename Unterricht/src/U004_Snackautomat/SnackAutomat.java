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
        // this.slot1 = slot1
        this.slot1 = slot1;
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
        // Ausgabe: Inhalt, Preis, Aktuelle Menge und Kapazitaet
        // Wichtig: Implementiere für jedes Produkt eine simple printInfo() Methode, um die gewünschten Infos auszugeben
    }

    // TODO: Methode "GetProductFromSlot(int slotNummer)" einbauen
    public void getProductFromSlot(int slotNummer)
    {
        // Idee: Menge im Slot um 1 reduzieren, ein Element aus List löschen, Fehlermeldung, falls der Slot leer ist
    }

    // TODO: Eine Methode schreiben, die alle Slots in ein Array oder eine Liste packt
    public ArrayList<Slot> fillSlotWithProducts()
    {
        // Idee: Wenn ein Slot komplett leer ist, soll der gesamte Slot vollgepackt werden mit neuen objecten vom dem Produkt

        return null;
    }

    // TODO: Methode "CountProducts" einbauen
    public void countProducts()
    {
        // Ausgabe: Gesamtanzahl aller Produkte im Automaten
    }

    // TODO: Methode "IsEmpty" für den gesamten Automaten
    // Prüfen, ob in allen Slots Menge == 0 ist


    public static void main(String[] args)
    {
        // TODO erstelle eine ArrayList mit 5 Snickers Objekten, verwende dafür eine for-Schleife und übergebe sie dem SnackAutomaten (inhalt)
        ArrayList<Snickers> inhalt = new ArrayList<Snickers>();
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
                    // verwende dafür eine for Schleife

                    //Snickers snickers = new Snickers("2323-23-23", 9.99f);
                    //snickers.printInfo();
                    break;
                case 2:
                    // TODO rufe hier die passende Methode auf, welche zu dem Menü Punkt 2 passt
                    /* die Methode soll erstmal keine Implementierung direkt haben, sondern nur ein Konsolen-Output haben, damit man sie testen kann
                    *  bereitgestellt ist dafür die Methode getProductFromSlot -> Zusatz: entferne in der Methode ein Element der ArrayListe
                    */
                    break;
                case 3:
                    // TODO rufe hier die passende Methode auf, welche zu dem Menü Punkt 3 passt
                    // TODO die Methode soll erstmal keine Implementierung direkt haben, sondern nur ein Konsolen-Output haben, damit man sie testen kann
                    break;
                case 4:
                    // TODO entwickle hier eine Methode, welche der ArrayList ein Snickers hinzufügt
                    break;
            }
        }

        // TODO: Methode schreiben, welche automatisch Slots per Schleife initialisiert
        // Beispiel: Slots in ein Array packen und Produkte dynamisch erzeugen

        // TODO: optional: Methode um ein neues Produkt in einen Slot nachzufüllen
    }
}
