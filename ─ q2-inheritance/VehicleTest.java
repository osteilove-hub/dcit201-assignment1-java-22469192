public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00,
                    "Madina to Legon"),

            new Taxi("GR-5678-25", 30.00, true),

            new IntercityBus("GR-9012-26", 50, 80.00,
                    "VIP Jeoun Transport"),

            new VipBus("GR-3456-27", 40, 100.00,
                    "STC Transport", true)
        };

        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {
            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }
    }
}
