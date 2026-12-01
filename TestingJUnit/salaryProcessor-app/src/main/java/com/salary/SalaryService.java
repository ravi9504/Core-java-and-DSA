package com.salary;

import java.math.BigDecimal;
import com.salary.Employee;
import com.salary.SalarySlip;
import com.salary.SalaryRepository;
public class SalaryService {
    private final SalaryRepository salaryRepository;
    public SalaryService(SalaryRepository salaryRepository){
        this.salaryRepository=salaryRepository;
    }

    public SalarySlip generateSalarySlip(Employee employee,BigDecimal bonus){
        if(employee==null){
            throw new IllegalArgumentException("Employee cannot be null");
        }
        if(employee.getMonthlySalary()==null || employee.getMonthlySalary().signum()<=0){
            throw new IllegalArgumentException("Invalid monthly salary");
        }
        if(bonus==null || bonus.signum()<=0){
            throw new IllegalArgumentException("Invalid bonus");
        }
        BigDecimal totalSalary= employee.getMonthlySalary().add(bonus);
        SalarySlip salarySlip= new SalarySlip(
            employee.getMonthlySalary(),
            bonus,
            employee.getId(),
            employee.getName(),
            totalSalary
        );
        salaryRepository.save(salarySlip);
        return salarySlip;
    }
}
