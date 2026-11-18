package TestingJUnit.employee-salary-processing-app.src.main.java.com.salary;

import TestingJUnit.employee.SalaryRecord;

public interface SalaryRepository {
    SalaryRecord save(SalaryRecord record);
}