public class VipBus extends IntercityBus {

    private final boolean hasWifi;

    // Constructor
    public VipBus(String registrationNumber, int capacity,
                  double baseFare, String company, boolean hasWifi) {

        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // Fare calculation
    @Override
    public double calculateFare(double km) {

        return 1.5 * super.calculateFare(km);
    }

    // Override vehicle details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
