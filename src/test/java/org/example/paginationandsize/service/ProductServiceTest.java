package org.example.paginationandsize.service;

import org.example.paginationandsize.dto.ProductResponse;
import org.example.paginationandsize.entity.Product;
import org.example.paginationandsize.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void shouldCallRepositoryWithSpecification() {

        Page<Product> page = new PageImpl<>(List.of());

        when(productRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(page);

        productService.getProducts(
                List.of("Laptop"),
                500.0,
                1500.0,
                1,
                10,
                PageRequest.of(0, 10)
        );

        verify(productRepository, times(1))
                .findAll(any(Specification.class), any(Pageable.class));
    }
}
