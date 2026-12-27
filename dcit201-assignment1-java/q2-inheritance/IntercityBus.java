public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int size, double baseFare, String company) {
        super(registrationNumber, size, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
