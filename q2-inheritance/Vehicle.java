// Name: Dennis Groos
// Student ID: 10963604
// Question 2: Inheritance (Transport Fares) - parent class

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    // Private: subclasses must use the getters
    private final String registrationNumber;
    private final int capacity;

    // Protected: subclasses can use this directly
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final: no subclass can override this method
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
