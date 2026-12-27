public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 3000),
            new HourlyEmployee("Fiifi codjoe", "EMP002", 20, 170),
            new CommissionEmployee("Ruskin Kudah", "EMP003",
                                   2000, 10000, 0.05),
            new Intern("Thomas Appaih", "EMP004")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("\nTotal Payroll: GHS %.2f%n",
                          Payroll.totalPayroll(staff));

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",
                          Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",
                          Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}