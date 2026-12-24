// Name: Dennis Groos
// Student ID: 10963604
// Question 2: Test program for the vehicle classes

public class VehicleTest {
    public static void main(String[] args) {
        // One array of the parent type holds every kind of vehicle
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-5678-23", 15, 2.00, "Madina - Accra"),
            new Taxi("GW-1111-22", 10.00, true),
            new IntercityBus("AS-2222-24", 50, 20.00, "STC"),
            new VipBus("GN-3333-25", 32, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }

        // The same taxi fare without A/C, to show that the 20% is not added
        Taxi noAc = new Taxi("GW-4444-22", 10.00, false);
        System.out.println("\nTaxi without A/C");
        System.out.println("  " + noAc.getDetails());
        System.out.printf("  Fare for %.0f km: GHS %.2f%n", km, noAc.calculateFare(km));

        // Methods that a VipBus gets from its parent classes
        VipBus vip = new VipBus("GN-5555-25", 32, 20.00, "VIP Jeoun", false);
        System.out.println("\nInherited getters on a VipBus");
        System.out.println("  " + vip.getRegistrationNumber() + ", " + vip.getCapacity()
                + " seats, " + vip.getCompany());
    }
}
