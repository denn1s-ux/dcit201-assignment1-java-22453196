public class Trotro extends Vehicle {
    private String direction;

    public Trotro(String registrationNumber, int size, double baseFare, String direction) {
        super(registrationNumber, capacity, baseFare);
        this.direction = direction;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + direction;
    }
}
