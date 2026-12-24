// Name: Dennis Groos
// Student ID: 10963604
// Question 3: Polymorphism - HourlyEmployee

public class HourlyEmployee extends Employee {
    private static final double NORMAL_HOURS = 160;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // no fixed monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    // Hours above 160 are paid at 1.5 times the normal rate
    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double extraHours = hoursWorked - NORMAL_HOURS;
        return NORMAL_HOURS * hourlyRate + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
