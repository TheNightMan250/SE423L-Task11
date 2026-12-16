package edu.se423l;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Employee {
    private static final BigDecimal THRESHOLD = new BigDecimal("100000");
    private static final BigDecimal LOW_RATE = new BigDecimal("0.10");
    private static final BigDecimal HIGH_RATE = new BigDecimal("0.15");

    private final String name;
    private final BigDecimal monthlySalary;

    public Employee(String name, BigDecimal monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is required.");
        }
        if (monthlySalary == null || monthlySalary.signum() <= 0) {
            throw new IllegalArgumentException("Monthly salary must be positive.");
        }
        if (monthlySalary.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Use at most two decimal places for salary.");
        }
        this.name = name.strip();
        this.monthlySalary = monthlySalary.setScale(2);
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMonthlySalary() {
        return monthlySalary;
    }

    public BigDecimal calculateAnnualSalary() {
        return monthlySalary.multiply(BigDecimal.valueOf(12));
    }

    public BigDecimal calculateBonus() {
        BigDecimal rate = monthlySalary.compareTo(THRESHOLD) <= 0 ? LOW_RATE : HIGH_RATE;
        return monthlySalary.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
