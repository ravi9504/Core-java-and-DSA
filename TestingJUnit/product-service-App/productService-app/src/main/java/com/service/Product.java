package com.service;

class Product {
    private String productName;
    private double price;

    public Product(String productName,double price) {
        this.price = price;
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }


   
}


