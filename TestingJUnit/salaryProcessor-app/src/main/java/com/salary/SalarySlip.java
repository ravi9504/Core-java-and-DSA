package com.salary;

import java.math.BigDecimal;

public class SalarySlip {
    private final Long employeeId;
    private final String employeeName;
    private final BigDecimal baseSalary;
    private final BigDecimal bonus;
    private final BigDecimal totalSalary;

    public SalarySlip(BigDecimal baseSalary, BigDecimal bonus, Long employeeId, String employeeName, BigDecimal totalSalary) {
        this.baseSalary = baseSalary;
        this.bonus = bonus;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.totalSalary = totalSalary;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public BigDecimal getBonus() {
        return bonus;
    }

    public BigDecimal getTotalSalary() {
        return totalSalary;
    }

}
