
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 3 - Polymorphism
 */

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Calculate hourly pay
    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }

        return (160 * hourlyRate)
                + ((hoursWorked - 160) * hourlyRate * 1.5);
    }

    // Return employee role
    @Override
    public String getRole() {
        return "Hourly";
    }

    // Getter for hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }
}
