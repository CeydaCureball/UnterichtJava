package U012_ProjektNordpol.Aufgabe;

public class OberelfTest {

    public static void main(String[] args) {

        Elf elf1 = new Elf("Buddy", 5.0,"Autos");
        Elf elf2 = new Elf("Dobby", 3.5,"Puppen");
        Elf elf3 = new Elf("ZZZ", 2.0,"Puppen");
        Elf elf4 = new Elf("XXX", 3.0,"Autos");
        Elf elf5 = new Elf("YYY", 2.5,"Puppen");


        Oberelf boss = new Oberelf("Boss Flöckchen");

        boss.teamHinzufuegen(elf1);
        boss.teamHinzufuegen(elf2);
        boss.teamHinzufuegen(elf3);
        boss.teamHinzufuegen(elf4);
        boss.teamHinzufuegen(elf5);

        System.out.println("--- Started Produktion ---");

        boss.teamProduzieren(4);

        boss.motivieren();

        //boss.teamProduzieren(2);

        System.out.println("Oberelf Enerjisi: " + boss.getEnergie());
        boss.pauseMachen();

    }
}
