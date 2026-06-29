package org.example.paginationandsize.controller;

import org.example.paginationandsize.dto.ProductResponse;
import org.example.paginationandsize.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void shouldReturnPagedProducts() throws Exception {

        ProductResponse response =
                new ProductResponse(1L, "Laptop", 1000.0, 5);

        Page<ProductResponse> page =
                new PageImpl<>(List.of(response));

        when(productService.getProducts(
                any(), any(), any(), any(), any(), any(Pageable.class)
        )).thenReturn(page);

        mockMvc.perform(get("/products")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Laptop"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    void shouldAcceptFilterParams() throws Exception {

        when(productService.getProducts(
                any(), any(), any(), any(), any(), any(Pageable.class)
        )).thenReturn(Page.empty());

        mockMvc.perform(get("/products")
                        .param("names", "Laptop,Phone")
                        .param("priceMin", "500")
                        .param("priceMax", "1500")
                        .param("quantityMin", "1")
                        .param("quantityMax", "10")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());

        verify(productService).getProducts(
                eq(List.of("Laptop", "Phone")),
                eq(500.0),
                eq(1500.0),
                eq(1),
                eq(10),
                any(Pageable.class)
        );
    }

    @Test
    void shouldSupportSorting() throws Exception {

        when(productService.getProducts(
                any(), any(), any(), any(), any(), any(Pageable.class)
        )).thenReturn(Page.empty());

        mockMvc.perform(get("/products")
                        .param("sort", "price,asc"))
                .andExpect(status().isOk());

        verify(productService).getProducts(
                any(),
                any(),
                any(),
                any(),
                any(),
                argThat(pageable ->
                        pageable.getSort().toString().contains("price")
                )
        );
    }
}