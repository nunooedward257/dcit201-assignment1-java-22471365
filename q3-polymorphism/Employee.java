
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 3 - Polymorphism
 */

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId,
                    double monthlySalary) {

        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // Calculate employee pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Return employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {

        return String.format(
                "ID: %s | Name: %s | Role: %s | Pay: GHS %.2f",
                getStaffId(),
                getName(),
                getRole(),
                calculatePay()
        );
    }
}
