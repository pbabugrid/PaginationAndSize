package org.example.paginationandsize.service;

import org.example.paginationandsize.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class ProductSpecification {

    public static Specification<Product> hasNames(List<String> names) {
        return (root, query, cb) ->
                names == null || names.isEmpty()
                        ? null
                        : root.get("name").in(names);
    }

    public static Specification<Product> priceGreaterThan(Double price) {
        return (root, query, cb) ->
                price == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("price"), price);
    }

    public static Specification<Product> priceLessThan(Double price) {
        return (root, query, cb) ->
                price == null
                        ? null
                        : cb.lessThanOrEqualTo(root.get("price"), price);
    }

    public static Specification<Product> quantityGreaterThan(Integer quantity) {
        return (root, query, cb) ->
                quantity == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("quantity"), quantity);
    }

    public static Specification<Product> quantityLessThan(Integer quantity) {
        return (root, query, cb) ->
                quantity == null
                        ? null
                        : cb.lessThanOrEqualTo(root.get("quantity"), quantity);
    }
}
