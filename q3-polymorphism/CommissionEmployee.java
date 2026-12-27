// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 3

public class CommissionEmployee extends Employee {
    private double totalSales;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double totalSales, double commissionRate) {
        super(name, staffId, baseSalary);
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + totalSales * commissionRate;
    }

    public double getTotalSales() {
        return totalSales;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
