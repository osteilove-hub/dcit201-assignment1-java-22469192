public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Method overloading: Default 10% bonus
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Method overloading: Custom percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " made GHS "
                    + commission.getSalesTotal() + " in sales.";
        }

        return e.getName() + " receives a fixed amount.";
    }
}