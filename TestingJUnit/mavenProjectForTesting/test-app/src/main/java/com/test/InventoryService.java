import TestingJUnit.mavenProjectForTesting.test.InventoryRepository;
import TestingJUnit.mavenProjectForTesting.test.NotificationService;
import TestingJUnit.mavenProjectForTesting.test.Order;

public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final NotificationService notificationService;

    public InventoryService(InventoryRepository inventoryRepository, NotificationService notificationService){
        this.inventoryRepository=inventoryRepository;
        this.notificationService=notificationService;
    }

    public void reserveProduct(Order order){
        inventoryRepository.reserve(order);
        notificationService.sendConfirmation(order);
    }
}
