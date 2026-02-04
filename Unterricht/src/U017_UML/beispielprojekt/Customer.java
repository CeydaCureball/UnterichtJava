package U017_UML.beispielprojekt;

import java.util.ArrayList;

public class Customer {

    private String name;
    private int energyLevel;
    private ArrayList<CupOfCoffee> consumedCoffees;

    public Customer(String name) {
        this.name = name;
        this.energyLevel = 50; //example value
        this.consumedCoffees = new ArrayList<>();
    }

    public void drinkCoffee(CupOfCoffee cupOfCoffee) {
        if (cupOfCoffee != null) {
            consumedCoffees.add(cupOfCoffee);
            energyLevel += 20;
            System.out.println(name + " drank a coffee.");
        }
    }
}