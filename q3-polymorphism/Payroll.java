
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 3 - Polymorphism
 */

public class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate default bonus of 10%
    public static double calculateBonus(Employee e) {

        return e.calculatePay() * 0.10;
    }

    // Calculate bonus using a given percentage
    public static double calculateBonus(Employee e,
                                        double percent) {

        return e.calculatePay() * percent / 100;
    }

    // Describe employee
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {

            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());

        } else if (e instanceof Intern) {

            return e.getName() + " receives a fixed amount.";

        } else {

            return e.getName() + " receives a monthly salary.";
        }
    }
}
