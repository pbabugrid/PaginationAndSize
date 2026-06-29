package org.example.paginationandsize.service;

import org.example.paginationandsize.entity.Product;
import org.example.paginationandsize.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ProductSpecificationTest {

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository.save(new Product(null, "Laptop", 1000.0, 5));
        productRepository.save(new Product(null, "Phone", 500.0, 10));
        productRepository.save(new Product(null, "Tablet", 300.0, 20));
    }

    @Test
    void shouldFilterByNames() {
        Specification<Product> spec =
                ProductSpecification.hasNames(List.of("Laptop", "Phone"));

        List<Product> result = productRepository.findAll(spec);

        assertEquals(2, result.size());
    }

    @Test
    void shouldFilterByPriceGreaterThan() {
        Specification<Product> spec =
                ProductSpecification.priceGreaterThan(600.0);

        List<Product> result = productRepository.findAll(spec);

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }

    @Test
    void shouldFilterByPriceLessThan() {
        Specification<Product> spec =
                ProductSpecification.priceLessThan(600.0);

        List<Product> result = productRepository.findAll(spec);

        assertEquals(2, result.size());
    }

    @Test
    void shouldFilterByQuantityGreaterThan() {
        Specification<Product> spec =
                ProductSpecification.quantityGreaterThan(15);

        List<Product> result = productRepository.findAll(spec);

        assertEquals(1, result.size());
        assertEquals("Tablet", result.get(0).getName());
    }

    @Test
    void shouldFilterByQuantityLessThan() {
        Specification<Product> spec =
                ProductSpecification.quantityLessThan(10);

        List<Product> result = productRepository.findAll(spec);

        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }
}
