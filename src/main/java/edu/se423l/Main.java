package edu.se423l;

import java.math.BigDecimal;
import java.util.Locale;

public final class Main {
    public static void main(String[] args) {
        if (args.length != 0 && args.length != 2) {
            System.err.println("Usage: java -jar employee-management-1.0.0.jar \"Name\" monthlySalary");
            System.exit(1);
        }
        try {
            Employee employee = args.length == 0
                    ? new Employee("Sara Ali", new BigDecimal("100000"))
                    : new Employee(args[0], new BigDecimal(args[1]));
            System.out.println("Employee: " + employee.getName());
            System.out.printf(Locale.US, "Monthly salary: Rs. %,.2f%n", employee.getMonthlySalary());
            System.out.printf(Locale.US, "Annual salary:  Rs. %,.2f%n", employee.calculateAnnualSalary());
            System.out.printf(Locale.US, "Bonus:          Rs. %,.2f%n", employee.calculateBonus());
        } catch (NumberFormatException e) {
            System.err.println("Enter a numeric monthly salary without commas.");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
