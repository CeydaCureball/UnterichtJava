package U017_UML.beispielprojekt;

import java.util.Random;

public class App {
    private CoffeeMachine coffeeMachine;
    private Customer customer;

    public void setCustomer(Customer customer) { this.customer = customer; }
    public Customer getCustomer() { return customer; }
    public void setCoffeeMachine(CoffeeMachine coffeeMachine) { this.coffeeMachine = coffeeMachine; }
    public CoffeeMachine getCoffeeMachine() { return coffeeMachine; }

    static void main() {
        String[] customerName = {"Björn",
                "Chiara", "Ravi", "Sloane", "Zhen", "Malik"};
        String[] coffeeTypes = {"Flat White", "Americano",
                "Cold Brew", "Turkish Coffee", "Espresso"};


        CoffeeMachine machineCoffee = new CoffeeMachine();
        Random rng = new Random();
        App simulationApp = new App();

        simulationApp.setCoffeeMachine(machineCoffee);

        for (String name : customerName) {
            Customer currentCustomer = new Customer(name);
            simulationApp.setCustomer(currentCustomer);

            int cupsNeeded = rng.nextInt(3) + 1;
            System.out.println(">>> " + name + " wants to drink " + cupsNeeded + " cup today.");

            for (int i = 0; i < cupsNeeded; i++) {
                String type = coffeeTypes[rng.nextInt(coffeeTypes.length)];
                float coffeeAmount = 14.0f + rng.nextFloat() * 12.0f;
                float waterAmount = 120.0f + rng.nextFloat() * 180.0f;

                System.out.printf("Order: %s (Beans: %.1fg, Water: %.1fml)",
                        type, coffeeAmount, waterAmount);

                CupOfCoffee cup = simulationApp.getCoffeeMachine().makeCoffee(coffeeAmount, waterAmount, type);

                if (cup == null) {
                    System.out.printf("!Cancel: The machine is empty. %s leaves disappointed !",
                            name);
                    System.out.println();
                    break;
                }

                simulationApp.getCustomer().drinkCoffee(cup);
            }
            System.out.println("-------------------------------------------------");
        }
    }
}
