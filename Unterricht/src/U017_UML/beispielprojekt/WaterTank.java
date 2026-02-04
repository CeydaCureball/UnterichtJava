package U017_UML.beispielprojekt;

public class WaterTank {
    private float waterLevel;
    private float minWaterLevel = 10.0f;
    private float maxWaterLevel = 2000.0f;

    public WaterTank(float startLevel) {
        this.waterLevel = startLevel;
    }

    public boolean useWater(float amount) {
        if (hasEnoughWater() && (waterLevel - amount >= minWaterLevel)) {
            waterLevel -= amount;
            return true;
        }
        return false;
    }

    public void refillWater(float amount) {
        if (waterLevel + amount <= maxWaterLevel) {
            waterLevel += amount;
        } else {
            waterLevel = maxWaterLevel;
        }
    }

    public boolean hasEnoughWater() {
        return waterLevel > minWaterLevel;
    }
}

