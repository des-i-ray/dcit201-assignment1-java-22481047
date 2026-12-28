// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 3 - Polymorphism

import java.util.Locale;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Asante", "S001", 4500.00),
            new HourlyEmployee("Abena Osei", "H002", 20.00, 180),
            new CommissionEmployee("Yaw Darko", "C003", 2000.00, 50000.00, 0.05),
            new Intern("Efua Quaye", "I004")
        };

        System.out.println("Staff");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll");
        System.out.printf(Locale.US, "GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("Bonus for " + staff[1].getName());
        System.out.printf(Locale.US, "Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf(Locale.US, "Custom  (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));

        System.out.println("describe()");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}