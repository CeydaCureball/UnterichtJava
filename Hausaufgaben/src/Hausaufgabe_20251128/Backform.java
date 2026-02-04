package Hausaufgabe_20251128;
import java.util.ArrayList;

public class Backform {


    String aroma;
    String verzierung;
    String form;
    boolean hatFrucht = false;
    double size;
    String material;


    public Backform(String aroma, String verzierung, String form, boolean hatFrucht) {
        this.aroma = aroma;
        this.verzierung = verzierung;
        this.form = form;
        this.hatFrucht = hatFrucht;
    }

    public Backform(String aroma, double size, String material){
        this.aroma = aroma;
        this.size = size;
        this.material = material;
    }
    public Backform(){

    }


    public static void  main(String []args){

        //objeckte erstellen

        Backform keks1 = new Backform("Schokolade",25.5,"Glas");
        Backform keks2 = new Backform("Zitrone", "Puderzucker", "Herz",false);
        Backform keks3 = new Backform("Zimt", "Nüsse", "Tannenbaum",true);
        Backform keks4 = new Backform("Weiss",35,"Silikon ");

        ArrayList<Backform> keksdose = new ArrayList<>();

        keksdose.add(keks1);
        keksdose.add(keks2);
        keksdose.add(keks3);
        keksdose.add(keks4);

        for(Backform k: keksdose){
            System.out.println("Aroma: " + k.aroma +
                    " | Form: " + (k.form == null ? "---" : k.form) +
                    " | Deko: " + (k.verzierung == null ? "---" : k.verzierung) +
                    " | Frucht: " + (k.hatFrucht ? "Fruchtig" : "Nicht fruchtig"));
        }

    }
}

