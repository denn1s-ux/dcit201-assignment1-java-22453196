// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 2

public class Taxi extends Vehicle {
    private boolean isAirConditioned;

    public Taxi(String reg, double baseFare, boolean isAirConditioned) {
        super(reg, 4, baseFare);
        this.isAirConditioned = isAirConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return isAirConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (isAirConditioned ? "Yes" : "No");
    }
}
