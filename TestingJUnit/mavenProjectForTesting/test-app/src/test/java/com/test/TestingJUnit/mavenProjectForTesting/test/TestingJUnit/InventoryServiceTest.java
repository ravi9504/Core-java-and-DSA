package com.test.TestingJUnit.mavenProjectForTesting.test.TestingJUnit;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.mockito.junit.jupiter.MockitoExtension;

import com.test.mavenProjectForTesting.test.InventoryRepository;
import com.test.mavenProjectForTesting.test.InventoryService;
import com.test.mavenProjectForTesting.test.NotificationService;
import com.test.mavenProjectForTesting.test.Order;

/*
    When inventory reservation fails with RuntimeException("Insufficient inventory"):
1. Configure the repository mock to throw the exception.
2. Call reserveProduct().
3. Verify the expected exception using JUnit.
4. Verify the exception message.
5. Verify reserve() was called exactly once.
6. Verify sendConfirmation() was never called. write for this
 */
@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {
    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private InventoryService inventoryService;

    @Test
    void inventoryReservationPassOrFail(){
        Order order=new Order(01232442, "Trousers", 5);
       doThrow(new RuntimeException("Insufficient inventory"))
    .when(inventoryRepository)
    .reserve(order);
        RuntimeException exception= assertThrows(RuntimeException.class,()->inventoryService.reserveProduct(order));

        assertEquals("Insufficient inventory", exception.getMessage());
        verify(inventoryRepository,times(1)).reserve(order);
        verify(notificationService,never()).sendConfirmation(order);
        
    } 
}
