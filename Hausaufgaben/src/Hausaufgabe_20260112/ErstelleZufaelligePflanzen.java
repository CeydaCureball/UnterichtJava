package Hausaufgabe_20260112;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ErstelleZufaelligePflanzen {

    public static void main(String[] args) {

        erstelleZufaelligePflanzen();

    }

    public static List<Pflanze> erstelleZufaelligePflanzen() {
        List<Pflanze> pflanzen = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= 20; i++) {
            boolean istVerwelkt = random.nextBoolean(); // zufällig true / false
            Pflanze p = new Pflanze("Pflanze_" + i, istVerwelkt);
            pflanzen.add(p);
        }

        return pflanzen;
    }
}
