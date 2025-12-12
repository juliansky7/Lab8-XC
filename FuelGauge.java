public class FuelGauge {
    private int fuelAmount;
    public static final int MAX_FUEL = 15;

    // Constructor
    public FuelGauge(int fuelAmount) {
        if (fuelAmount > MAX_FUEL) {
            this.fuelAmount = MAX_FUEL;
        } else {
            this.fuelAmount = fuelAmount;
        }
    }

    // Add fuel (fill up)
    public void fillUp() {
        fuelAmount = MAX_FUEL;
    }

    // Decrement fuel by 1 gallon
    public void burnFuel() {
        if (fuelAmount > 0) {
            fuelAmount--;
        }
    }

    // Getter
    public int getFuelAmount() {
        return fuelAmount;
    }

    @Override
    public String toString() {
        return "Fuel Level: " + fuelAmount + " gallons";
    }
}
