
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 3 - Polymorphism
 */

public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {

        super(name, staffId, 1200);
    }

    // Return employee role
    @Override
    public String getRole() {
        return "Intern";
    }
}
