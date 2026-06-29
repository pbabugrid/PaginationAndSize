package org.example.paginationandsize.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.example.paginationandsize.dto.PaginatedResponse;
import org.example.paginationandsize.dto.ProductRequest;
import org.example.paginationandsize.dto.ProductResponse;
import org.example.paginationandsize.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request){
        return productService.create(request);
    }

//    @GetMapping
//    public List<ProductResponse> getAll(){
//        return productService.getAll();
//    }

    @GetMapping("/{id}")
    public ProductResponse getById(
            @PathVariable @Positive(message = "Id must be positive") Long id) {
        return productService.getById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable @Positive(message = "Id must be positive") Long id,
            @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable @Positive(message = "Id must be positive") Long id) {
        productService.delete(id);
    }

//    @GetMapping
//    public Page<ProductResponse> getAllProducts(Pageable pageable) {
//        return productService.getAllProducts(pageable);
//    }

//    @GetMapping
//    public PaginatedResponse<ProductResponse> getAllProducts(Pageable pageable) {
//
//        Page<ProductResponse> page =
//                productService.getAllProducts(pageable);
//
//        return new PaginatedResponse<>(
//                page.getContent(),
//                page.getTotalElements(),
//                page.getNumber(),
//                page.getTotalPages(),
//                page.getSize()
//        );
//    }

    @GetMapping
    public Page<ProductResponse> getProducts(
            @RequestParam(required = false) List<String> names,
            @RequestParam(required = false) Double priceMin,
            @RequestParam(required = false) Double priceMax,
            @RequestParam(required = false) Integer quantityMin,
            @RequestParam(required = false) Integer quantityMax,
            Pageable pageable) {

        return productService.getProducts(
                names,
                priceMin,
                priceMax,
                quantityMin,
                quantityMax,
                pageable
        );
    }

}
