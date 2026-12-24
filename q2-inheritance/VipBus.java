// Name: Dennis Groos
// Student ID: 10963604
// Question 2: Inheritance - VipBus

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // 1.5 times the IntercityBus fare
    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
