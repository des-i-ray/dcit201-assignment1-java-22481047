// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 3 - Polymorphism

import java.util.Locale;

public class Payroll {

    private Payroll() { } 

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        if (staff == null) return total;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            throw new IllegalArgumentException("Employee must not be null.");
        }
        if (percent < 0) {
            throw new IllegalArgumentException("Percent must not be negative.");
        }
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format(Locale.US, "%s worked %.1f hours.",
                    h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format(Locale.US, "%s sold GHS %.2f this month.",
                    c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is paid a fixed amount.";
        }
    }
}