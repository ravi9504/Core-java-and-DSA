package com.salary;

@ExtendWith(MockitoExtension.class)
class SalaryServiceTest {

    // 1. Which annotation should be here?
    __________________
    private SalaryRepository salaryRepository;

    // 2. Which annotation should be here?
    __________________
    private NotificationService notificationService;

    // 3. Which annotation should be here?
    __________________
    private SalaryService salaryService;
    @Test
void shouldProcessEmployeeSalarySuccessfully() {

    Employee employee =
            new Employee(1L, "Ravi", 50000);

    // 1. Configure the repository mock to return
    // the record passed to save().
    ______________________________

    // 2. Call the actual SalaryService method.
    ______________________________

    // 3. Check the bonus is 5000.
    ______________________________

    // 4. Check the total salary is 55000.
    ______________________________

    // 5. Verify repository save was called once.
    ______________________________

    // 6. Verify notification was sent once.
    ______________________________
}
}
