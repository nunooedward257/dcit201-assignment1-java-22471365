
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 2 - Inheritance
 */

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    // Constructor
    public VipBus(String registrationNumber, int capacity,
                  double baseFare, String company,
                  boolean hasWifi) {

        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // Calculate VIP fare
    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    // Display VIP bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: "
                + (hasWifi ? "Yes" : "No");
    }
}
