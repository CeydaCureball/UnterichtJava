package U017_UML.beispielprojekt;

public class CoffeeMachine {

    private float energyUsage;
    private String status;
    private WaterTank waterTank;
    private CoffeeContainer coffeeContainer;

    public CoffeeMachine() {
        this.waterTank = new WaterTank(2000.0f);
        this.coffeeContainer = new CoffeeContainer(500.0f);
        this.status = "Ready";
    }

    public CupOfCoffee makeCoffee(float coffeeAmount, float waterAmount, String coffeeType) {
        if (waterTank.useWater(waterAmount) && coffeeContainer.useCoffee(coffeeAmount)) {
            return new CupOfCoffee(waterAmount, coffeeAmount, coffeeType);
        }
        this.status = "Not enough!!";
        return null;
    }
}
