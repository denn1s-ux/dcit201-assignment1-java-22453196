public class Vehicle {
    private final String registrationNumber;
    private final int size;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int size, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.size = size;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getSize() {
        return size;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + size;
    }
}
