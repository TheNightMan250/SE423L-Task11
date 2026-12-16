package edu.se423l;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    void annualSalaryExcludesBonus() {
        Employee employee = new Employee("Sara Ali", new BigDecimal("82500.25"));
        assertEquals("Sara Ali", employee.getName());
        assertEquals(new BigDecimal("82500.25"), employee.getMonthlySalary());
        assertEquals(new BigDecimal("990003.00"), employee.calculateAnnualSalary());
    }

    @ParameterizedTest
    @CsvSource({"80000, 8000.00", "99999.99, 10000.00", "120000, 18000.00", "100000.10, 15000.02"})
    void appliesRateAndRoundsToPaisa(BigDecimal monthly, BigDecimal expected) {
        assertEquals(expected, new Employee("Ali", monthly).calculateBonus());
    }

    @Test
    void exactThresholdGetsFifteenPercent() {
        Employee employee = new Employee("Ali", new BigDecimal("100000"));
        assertEquals(new BigDecimal("15000.00"), employee.calculateBonus());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"0", "-0.01", "-50000", "125.123"})
    void rejectsInvalidSalary(String value) {
        BigDecimal salary = value == null ? null : new BigDecimal(value);
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", salary));
    }
}
