// Name: Dennis Groos
// Student ID: 10963604
// Question 3: Test program for the payroll classes

public class PayrollTest {
    public static void main(String[] args) {
        // One array of the parent type holds every kind of employee
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4500),
            new HourlyEmployee("Kofi Boateng", "S002", 20, 170),
            new CommissionEmployee("Esi Owusu", "S003", 2000, 30000, 0.05),
            new Intern("Yaw Asante", "S004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus at 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // 160 hours or less has no overtime
        System.out.println("\n--- Hourly worker with no overtime ---");
        System.out.println(new HourlyEmployee("Efua Addo", "S005", 20, 160));
    }
}
