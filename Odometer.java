public class Odometer {
    private FuelGauge gauge;   // Aggregation
    private int mileage;       // Current mileage
    private int milesSinceAddingFuel; // Optional tracker

    // Constructor
    public Odometer(FuelGauge gauge, int mileage) {
        this.gauge = gauge;
        this.mileage = mileage;
        this.milesSinceAddingFuel = 0;
    }

    // Increment mileage
    public void driveOneMile() {
        mileage++;
        milesSinceAddingFuel++;

        // Every 24 miles, burn 1 gallon
        if (milesSinceAddingFuel == 24) {
            gauge.burnFuel();
            milesSinceAddingFuel = 0;
        }
    }

    public int getMileage() {
        return mileage;
    }

    @Override
    public String toString() {
        return "Mileage: " + mileage + " miles, " + gauge.toString();
    }
}
