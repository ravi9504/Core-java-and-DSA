package com.salary;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import org.mockito.junit.jupiter.MockitoExtension;
/**
 * Unit test for simple App.
 */
@ExtendWith(MockitoExtension.class)
public class SalaryServiceTest {

    @Mock
    private SalaryRepository salaryRepository;

    @InjectMocks
    private SalaryService salaryService;

    private Employee employee;
    @BeforeEach
    void setUp(){
        employee= new Employee(101L,new BigDecimal("50000"), "Ravi" );
    }
    //Successful salary generation 
    @Test
    public void shouldGenerateSalarySlipSuccessfully() {
        BigDecimal bonus= new BigDecimal("5000");
        SalarySlip result= salaryService.generateSalarySlip(employee, bonus);
        assertNotNull(result);
        assertEquals(0,new BigDecimal("55000").compareTo(result.getTotalSalary()));
        assertEquals("Ravi", result.getEmployeeName());
        verify(salaryRepository,times(1)).save(any(SalarySlip.class));

    }
    //Argument Captor
    @Test 
    void shouldCaptureSalarySlip(){
        BigDecimal bonus= new BigDecimal("5000");
        ArgumentCaptor<SalarySlip>captor= ArgumentCaptor.forClass(SalarySlip.class);
        salaryService.generateSalarySlip(employee, bonus);
        verify(salaryRepository).save(captor.capture());
        SalarySlip captured= captor.getValue();
        assertAll(
            ()->assertEquals(101L, captured.getEmployeeId()),
            ()->assertEquals("Ravi", captured.getEmployeeName()),
            ()->assertEquals(0, new BigDecimal("55000").compareTo(captured.getTotalSalary())),
            ()->assertEquals(0, new BigDecimal("5000").compareTo(captured.getBonus())),
            ()->assertEquals(0, new BigDecimal("50000").compareTo(captured.getBaseSalary()))
        );
    }
    //Capture multiple salary slips
    @Test 
    void shouldCaptureMultipleSalarySlips(){
        Employee employee1= new Employee(101L, new BigDecimal("50000"), "Ravi");
        Employee employee2= new Employee(102L, new BigDecimal("40000"), "Amit");
        ArgumentCaptor<SalarySlip>captor= ArgumentCaptor.forClass(SalarySlip.class);
        salaryService.generateSalarySlip(employee1, new BigDecimal("5000"));
        salaryService.generateSalarySlip(employee2, new BigDecimal("4000"));
        verify(salaryRepository,times(2)).save(captor.capture());
        List<SalarySlip>captured= captor.getAllValues();
        assertEquals(2, captured.size());
        assertEquals("Ravi", captured.get(0).getEmployeeName());
        assertEquals("Amit", captured.get(1).getEmployeeName());
    }
    // Null Employee
    @Test 
    void shouldThrowExceptionWhenEmployeeIsNull(){
        assertThrows(IllegalArgumentException.class,()->salaryService.generateSalarySlip(null, new BigDecimal("4000")));
        verifyNoInteractions(salaryRepository);
    }
    //Zero Salary
    @Test 
    void shouldThrowExceptionWhenSalaryIsZero(){
        Employee invalidEmployee= new Employee(103L, BigDecimal.ZERO, "John");
        assertThrows(IllegalArgumentException.class, ()->salaryService.generateSalarySlip(invalidEmployee, new BigDecimal("4000")));
        verify(salaryRepository,never()).save(any(SalarySlip.class));
    }
    //Negative Bonus
    @Test 
    void shouldThrowExceptionWhenBonusIsNegative(){
        assertThrows(IllegalArgumentException.class, ()->salaryService.generateSalarySlip(employee, new BigDecimal("-4000")));
        verify(salaryRepository,never()).save(any(SalarySlip.class));
    }

    //Parametrized Negative Bonus Test
    @ParameterizedTest 
    @ValueSource (strings={"-1","-50","-100","-5000"})
    void shouldRejectNegaticeBonuses(String bonus){
        assertThrows(IllegalArgumentException.class, ()->salaryService.generateSalarySlip(employee, new BigDecimal(bonus)));
        verifyNoInteractions(salaryRepository);
    }

    // Repository failure
    @Test 
    void shouldPropagateRepositoryException(){
        doThrow(new RuntimeException("Database unavailable")).when(salaryRepository).save(any(SalarySlip.class));
        RuntimeException exception= assertThrows(RuntimeException.class, ()->salaryService.generateSalarySlip(employee ,new BigDecimal("5000")));
        assertEquals("Database unavailable", exception.getMessage());
        verify(salaryRepository,times(1)).save(any(SalarySlip.class)
        );
    }

}
