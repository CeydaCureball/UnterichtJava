package U006_OOP_1;

import U006_OOP_1.Produkte.Mars;
import U006_OOP_1.Produkte.Snickers;
import U006_OOP_1.Produkte.Twix;

public class Automaten {
    public static void main(String[] args)
    {
        System.out.println("------Snickers------");
        Snickers snickers1 = new Snickers("12.12.2025","Chrunchy");
        Snickers snickers2 = new Snickers("25.01.2026","Classic");
        snickers1.ShowDetails();
        snickers2.ShowDetails();

        System.out.println("------Mars------");
        Mars mars1 = new Mars("12.12.2025", "Protein", "Groß");
        Mars mars2 = new Mars("04.08.2026", "Classic", "Klein");
        mars1.ShowDetails();
        mars2.ShowDetails();

        System.out.println("------Twix------");
        Twix twix1 = new Twix("26.03.2026", "Classic", "Normal");
        Twix twix2 = new Twix("14.08.2026", "White", "Übergroß");
        twix1.ShowDetails();
        twix2.ShowDetails();


    }
}
