package org.example.paginationandsize.service;


import org.example.paginationandsize.dto.ProductRequest;
import org.example.paginationandsize.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    ProductResponse getById(Long id);

    List<ProductResponse> getAll();

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);

    Page<ProductResponse> getAllProducts(Pageable pageable);

    Page<ProductResponse> getProducts(List<String> names,
                                      Double priceMin,
                                      Double priceMax,
                                      Integer quantityMin,
                                      Integer quantityMax,
                                      Pageable pageable
    );
}
