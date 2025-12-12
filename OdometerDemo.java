public class OdometerDemo {
    public static void main(String[] args) {
        // Use Case 1: Start with 6 gallons, 1000 miles
        FuelGauge gauge1 = new FuelGauge(6);
        Odometer odometer1 = new Odometer(gauge1, 1000);

        System.out.println("=== Use Case 1 ===");
        gauge1.fillUp(); // Fill tank to max
        System.out.println("Filled up: " + odometer1);

        // Run until empty
        while (gauge1.getFuelAmount() > 0) {
            odometer1.driveOneMile();
        }
        System.out.println("Tank empty at: " + odometer1);

        // Use Case 2: Start with 8 gallons, 999,850 miles
        FuelGauge gauge2 = new FuelGauge(8);
        Odometer odometer2 = new Odometer(gauge2, 999850);

        System.out.println("\n=== Use Case 2 ===");
        gauge2.fillUp(); // Fill tank to max
        System.out.println("Filled up: " + odometer2);

        // Run until empty
        while (gauge2.getFuelAmount() > 0) {
            odometer2.driveOneMile();
        }
        System.out.println("Tank empty at: " + odometer2);
    }
}
