package TestingJUnit.mavenProjectForTesting.test-app.src.test.java.com.test;

import javax.management.Notification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import com.test.mavenProjectForTesting.test.InventoryRepository;
import com.test.mavenProjectForTesting.test.InventoryService;
import com.test.mavenProjectForTesting.test.NotificationService;
import com.test.mavenProjectForTesting.test.Order;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {
    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMock
    private InventoryService inventoryService;

    @Test
    void inventoryReservationPassOrFail(){
        Order order=new Order(01232442, "Trousers", 5);
        when(inventoryService.reserveProduct(order)).thenReturn(order);
        
    } 
}
