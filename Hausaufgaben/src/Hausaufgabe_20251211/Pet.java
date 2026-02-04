package Hausaufgabe_20251211;

public class Pet {

    private String name;
    private int age;
    private String sound;

    private static int petCounter = 0;


    public Pet(String name, int age, String sound) {
        this.name = name;
        this.age = age;
        this.sound = sound;

        petCounter++;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void haveBirthday() {
        age++;
        System.out.println(name + " hat Geburtstag und ist jetzt " + age + " Jahre alt!");
    }


    public void makeSound() {
        System.out.println(name + " macht: " + sound + "!");
    }

    public void describe() {
        System.out.println(name + " ist " + age + " Jahre alt und macht '" + sound + "'.");
    }

    public static void printTotalPets() {
        System.out.println("Es wurden bisher " + petCounter + " Haustiere erstellt.");
    }

    @Override
    public String toString() {
        return "Pet{name='" + name + "', age=" + age + ", sound='" + sound + "'}";
    }
}
