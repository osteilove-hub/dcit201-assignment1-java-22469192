
/*
 * Name: Steilove Ohene-sabi
 * Student ID: 22469192
 * Question: 2 - Inheritance
 */

public class Taxi extends Vehicle {

    private final boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare, boolean airConditioned) {

        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    // Override vehicle fare calculation
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    // Override vehicle details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
