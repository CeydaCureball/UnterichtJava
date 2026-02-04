package U017_UML.beispielprojekt;

public class CoffeeContainer {

    private float coffeeAmount;
    private float minCoffeeAmount = 5.0f;
    private float maxCoffeeAmount = 500.0f;

    public CoffeeContainer(float startAmount) {
        this.coffeeAmount = startAmount;
    }

    public boolean useCoffee(float amount) {
        if (hasEnoughCoffee() && (coffeeAmount - amount >= minCoffeeAmount)) {
            coffeeAmount -= amount;
            return true;
        }
        return false;
    }

    public void refillCoffee(float amount) {
        if (coffeeAmount + amount <= maxCoffeeAmount) {
            coffeeAmount += amount;
        } else {
            coffeeAmount = maxCoffeeAmount;
        }
    }

    public boolean hasEnoughCoffee() {
        return coffeeAmount > minCoffeeAmount;
    }
}
