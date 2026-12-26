
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 2 - Inheritance
 */

public class IntercityBus extends Vehicle {

    private String company;

    // Constructor
    public IntercityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    // Getter for company
    public String getCompany() {
        return company;
    }

    // Display bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Company: " + company;
    }
}
