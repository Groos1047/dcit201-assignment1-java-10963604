// Name: Dennis Groos
// Student ID: 10963604
// Question 3: Polymorphism - Intern

public class Intern extends Employee {
    private static final double STIPEND = 1200;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // calculatePay() is inherited, so it returns the stipend
    @Override
    public String getRole() {
        return "Intern";
    }
}
