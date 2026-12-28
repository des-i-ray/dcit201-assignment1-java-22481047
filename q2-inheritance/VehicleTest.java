// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-5521-23", 18, 2.00, "Circle - Madina"),
            new Taxi("GW-7788-24", 10.00, true),
            new IntercityBus("AS-4410-22", 60, 20.00, "OA Travel"),
            new VipBus("GE-9001-25", 45, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        System.out.println("Fares for a " + km + " km trip\n");

        for (Vehicle v : fleet) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare: GHS %.2f%n%n", v.calculateFare(km));
        }
    }
}