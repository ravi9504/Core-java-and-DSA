package com.service;

import java.util.List;


class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void saveProducts(List<Product> products) {
        for (Product product : products) {
            repository.save(product);
        }
    }
}
