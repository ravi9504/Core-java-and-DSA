package com.test.mavenProjectForTesting.test;

import com.test.mavenProjectForTesting.test.NotificationService;
import com.test.mavenProjectForTesting.test.Order;
import mavenProjectForTesting.test.InventoryRepository;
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
