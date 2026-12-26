
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Ama Mensah", "EMP001", 5000),

                new HourlyEmployee("Kojo Asare", "EMP002",
                        20, 180),

                new CommissionEmployee("Akua Boateng", "EMP003",
                        2000, 10000, 0.05),

                new Intern("Yaw Owusu", "EMP004")
        };

        // Print all employees
        System.out.println("EMPLOYEE PAYROLL");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Print total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Print bonuses for first employee
        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        // Describe all employees
        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
