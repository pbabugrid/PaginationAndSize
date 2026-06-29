package org.example.paginationandsize.dto;

public record ProductResponse (
        Long id,
        String name,
        Double price,
        Integer quantity
){
}
