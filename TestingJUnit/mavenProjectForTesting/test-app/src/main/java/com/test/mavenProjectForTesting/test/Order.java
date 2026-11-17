package com.test.mavenProjectForTesting.test;

public class Order {
    private Long orderId;
    private String productName;
    private int quantity;

    public Order(Long orderId,String productName, int quantity){
        this.orderId=orderId;
        this.productName=productName;
        this.quantity=quantity;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    
}
