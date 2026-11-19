package com.salary;

import com.salary.SalaryRepository;
import com.salary.NotificationService;
import TestingJUnit.employee.SalaryRecord;
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final NotificationService notificationService;

    public SalaryService(
            SalaryRepository salaryRepository,
            NotificationService notificationService) {

        this.salaryRepository = salaryRepository;
        this.notificationService = notificationService;
    }

    public SalaryRecord processSalary(Employee employee) {

        double bonus = employee.getSalary() * 0.10;

        double totalSalary = employee.getSalary() + bonus;

        SalaryRecord record =
                new SalaryRecord(employee, bonus, totalSalary);

        SalaryRecord savedRecord = salaryRepository.save(record);

        notificationService.sendSalaryNotification(savedRecord);

        return savedRecord;
    }
}
