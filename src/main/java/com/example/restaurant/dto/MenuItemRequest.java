
package com.example.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record MenuItemRequest(

        @NotBlank(message = "Menu item name is required")
        @Size(max = 255, message = "Menu item name must not exceed 255 characters")
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        Integer price,

        @NotNull(message = "Availability is required")
        Boolean available,

        @NotNull(message = "Category ID is required")
        @Positive(message = "Category ID must be greater than zero")
        Long categoryId

) {}
