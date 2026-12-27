// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000),
            new HourlyEmployee("Asantewaa Agbley", "ST002", 30, 170),
            new CommissionEmployee("Stephanie Abrokwah", "ST003", 2000, 15000, 0.05),
            new Intern("Ella Asare", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
