package Hausaufgabe_20251211;


public class PetDemo {
    public static void main(String[] args) {


        Pet p1 = new Pet("Bella", 4, "Wuff!");
        Pet p2 = new Pet("Luna", 2, "Miau!");
        Pet p3 = new Pet("Rocky", 1, "Grrrr!");


        p1.haveBirthday();
        p3.haveBirthday();

        System.out.println();

        p1.describe();
        p2.describe();
        p3.describe();

        System.out.println();


        p1.makeSound();
        p2.makeSound();
        p3.makeSound();

        System.out.println();


        Pet.printTotalPets();
    }
}
