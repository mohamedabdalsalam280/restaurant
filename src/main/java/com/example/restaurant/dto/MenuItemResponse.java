
package com.example.restaurant.dto;

public record MenuItemResponse(
        Long id,
        String name,
        Integer price,
        Boolean available,
        Long categoryId
) {}
