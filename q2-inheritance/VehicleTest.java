
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

                new Trotro("GR-1234-24", 15, 10.0,
                        "Madina - Accra"),

                new Taxi("GT-5678-24", 20.0, true),

                new IntercityBus("GC-9876-24", 50, 40.0,
                        "STC"),

                new VipBus("GV-4321-24", 30, 60.0,
                        "VIP Jeoun", true)
        };

        // Display details and fares
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------");
        }
    }
}
