// Name: Dennis Groos
// Student ID: 10963604
// Question 3: Polymorphism - Payroll helper methods

public class Payroll {

    // Each object works out its own pay
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overloaded method 1: the bonus is 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Overloaded method 2: the caller chooses the percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Pattern matching: checks the type and creates the variable in one step
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.0f hours", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}
