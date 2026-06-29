package org.example.paginationandsize.service;

import org.example.paginationandsize.dto.ProductRequest;
import org.example.paginationandsize.dto.ProductResponse;
import org.example.paginationandsize.entity.Product;
import org.example.paginationandsize.exception.ResourceNotFoundException;
import org.example.paginationandsize.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        Product saved = productRepository.save(product);
        return map(saved);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));
        return map(product);
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream().map(this::map).toList();
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));

        product.setName(request.name());
        product.setQuantity(request.quantity());
        product.setPrice(request.price());
        return map(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"));

        productRepository.delete(product);
    }

    private ProductResponse map(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(product -> new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getQuantity()
                ));
    }

    public Page<ProductResponse> getProducts(
            List<String> names,
            Double priceMin,
            Double priceMax,
            Integer quantityMin,
            Integer quantityMax,
            Pageable pageable) {

        Specification<Product> spec = Specification
                .where(ProductSpecification.hasNames(names))
                .and(ProductSpecification.priceGreaterThan(priceMin))
                .and(ProductSpecification.priceLessThan(priceMax))
                .and(ProductSpecification.quantityGreaterThan(quantityMin))
                .and(ProductSpecification.quantityLessThan(quantityMax));

        return productRepository.findAll(spec, pageable)
                .map(product -> new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getQuantity()
                ));
    }
}
