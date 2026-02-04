package Hausaufgabe_20251205;

public class Main {

    public static void main(String[] args) {

        Motorrad motorrad1 = new Motorrad("Kawasaki", "Grün", 2024,2);

        Motorrad motorrad2 = new Motorrad("Honda", "Rot", 2022,1);

        Motorrad motorrad3 = new Motorrad("BMW", "Blau", 2019,5);


        Motorrad [] motorrad = {motorrad1, motorrad2, motorrad3};

        for (Motorrad m : motorrad) {
            m.infoMotorrad();
        }

        int arrayGroeße = 10;
        Produkt[] produktArrayMitSchleife = new Produkt[arrayGroeße];


        for (int i = 0; i < arrayGroeße; i++)
        {
            Produkt produkt = new Produkt("Gummi",1.25,10);
            produktArrayMitSchleife[i] = produkt;
        }

        for (int i = 0; i < produktArrayMitSchleife.length; i++) {
            produktArrayMitSchleife[i].infoProdukt();
        }

        System.out.println("Länge des Arrays: " + produktArrayMitSchleife.length);
    }
}
