package com.service;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit test for simple App.
*/
@ExtendWith(MockitoExtension.class)
public class productServiceTest {

    /**
     Your task: write a JUnit 5 + Mockito test that:
1. Creates a mock of ProductRepository.
2. Injects it into ProductService.
3. Creates two products: Laptop (55000) and Mobile (25000).
4. Calls saveProducts().
5. Captures both arguments passed to save().
6. Verifies that save() was called exactly twice.
7. Uses getAllValues() to assert both product names and prices.
     */
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCaptureMultipleProducts(){
    Product laptop= new Product("Laptop",55000);
    Product Mobile= new Product("Mobile",25000);

    //call the real service
    productService.saveProducts(List.of(laptop,Mobile));
    

    //capture arguments passed to repository
    ArgumentCaptor<Product>captor= ArgumentCaptor.forClass(Product.class);

    verify(productRepository,times(2)).save(captor.capture());

    List<Product>capturedProduct= captor.getAllValues();
    assertEquals(2,capturedProduct.size());
    assertEquals( "Laptop",capturedProduct.get(0).getProductName());
    assertEquals(55000,capturedProduct.get(0).getPrice());

    assertEquals("Mobile", capturedProduct.get(1).getProductName());
    assertEquals(25000, capturedProduct.get(1).getPrice());

    }

}
