package com.salary;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.mockito.junit.jupiter.MockitoExtension;


import TestingJUnit.employee.SalaryRecord;
import TestingJUnit.employee.SalaryRepository;

@ExtendWith(MockitoExtension.class)
class SalaryServiceTest {

    @Mock
    private SalaryRepository salaryRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private SalaryService salaryService;
    @Test
void shouldProcessEmployeeSalarySuccessfully() {

    Employee employee =
            new Employee(1L, "Ravi", 50000);

    // 1. Configure the repository mock to return
    // the record passed to save().
    when(salaryRepository.save(any(SalaryRecord.class))).thenReturn(SalaryRecord);

    // 2. Call the actual SalaryService method.
    SalaryRecord result= salaryService.processSalary(employee);

    // 3. Check the bonus is 5000.
    assertEquals(5000, result.getBonus());

    // 4. Check the total salary is 55000.
    assertEquals(55000, result.getTotalSalary());

    // 5. Verify repository save was called once.
    verify(salaryRepository,times(1)).save(any(SalaryRecord.class));

    // 6. Verify notification was sent once.
    verify(notificationService,times(1)).sendSalaryNotification(result);
}
}
