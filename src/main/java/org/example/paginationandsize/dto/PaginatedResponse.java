package org.example.paginationandsize.dto;

import java.util.List;

public record PaginatedResponse<T>(
        List<T> items,
        long totalItems,
        int currentPage,
        int totalPages,
        int pageSize
) {
}
