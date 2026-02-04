package Hausaufgabe_20260112;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static Hausaufgabe_20260112.ErstelleZufaelligePflanzen.erstelleZufaelligePflanzen;


public class SmartGarden {
    public static void main(String[] args) {


        List<Pflanze> neuePflanzen = hinzufuegenPflanzen();
        //schrittEins(neuePflanzen);
        //schrittZwei(neuePflanzen);
        schrittDreiA(neuePflanzen);
        schrittDreiB(neuePflanzen);


        List<Pflanze> zufaelligePflanzen = ErstelleZufaelligePflanzen.erstelleZufaelligePflanzen();

        System.out.println("Vor der Reinigung:");
        System.out.println(zufaelligePflanzen);

        // Teste die Lösung
        schrittDreiB(zufaelligePflanzen);

        System.out.println("Nach der Reinigung:");
        System.out.println(zufaelligePflanzen);

    }

    public static void schrittEins(List<Pflanze> pflanzen) {

        for (Pflanze p : pflanzen) {
            if(p.isVerwelkt()){
                pflanzen.remove(p);
            }

            /*ConcurrentModificationException
             * Man iteriert über die Liste und zerstört gleichzeitig ihre Struktur*/
        }
    }
    public static void schrittZwei(List<Pflanze> pflanzen) {
        for(int i = 0 ; i<pflanzen.size() ; i++){
            if(pflanzen.get(i).isVerwelkt()){
                pflanzen.remove(i);
            }
        }
        /*  Wenn zwei verwelkte Pflanzen hintereinander stehen,
         * bleibt die zweite in der Liste.
         *
         *
         * Nach remove(i) rutschen alle Elemente nach links.
         * Der Index i wird erhöht → ein Element wird übersprungen.*/
    }
    public static void schrittDreiA(List<Pflanze> pflanzen) {
        for(int i = 0 ; i<pflanzen.size() ; i++){
            if(pflanzen.get(i).isVerwelkt()){
                pflanzen.remove(i);
                i--; //KORREKTUR: Index zurücksetzen, damit kein Element übersprungen wird
            }
        }
    }
    public static void schrittDreiB(List<Pflanze> pflanzen) {
        Iterator<Pflanze> it = pflanzen.iterator();

        while (it.hasNext()) {
            if (it.next().isVerwelkt()) {
                it.remove(); // sichere Entfernung während der Iteration
            }
        }
    }

    public static List<Pflanze> hinzufuegenPflanzen(){
        List<Pflanze> pflanzen = new ArrayList<>();
        pflanzen.add(new Pflanze("Tomate", false));
        pflanzen.add(new Pflanze("Salat", true));
        pflanzen.add(new Pflanze("Gurke", true));
        pflanzen.add(new Pflanze("Paprika", false));

        return pflanzen;
    }
}
