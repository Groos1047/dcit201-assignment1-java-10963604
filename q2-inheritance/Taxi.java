// Name: Dennis Groos
// Student ID: 10963604
// Question 2: Inheritance - Taxi

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare); // a taxi always has a capacity of 4
        this.airConditioned = airConditioned;
    }

    // Normal fare, plus 20% if the taxi has A/C
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
