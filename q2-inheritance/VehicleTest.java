// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
            new Taxi("GW-2345-24", 20.00, true),
            new IntercityBus("GT-3456-24", 45, 50.00, "STC"),
            new VipBus("GV-4567-24", 30, 80.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
