package com.salary;

import java.math.BigDecimal;

public class Employee {
    private final Long id;
    private final String name;
    private final BigDecimal monthlySalary;   

    public Employee(Long id, BigDecimal monthlySalary, String name) {
        this.id = id;
        this.monthlySalary = monthlySalary;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMonthlySalary() {
        return monthlySalary;
    }
}
