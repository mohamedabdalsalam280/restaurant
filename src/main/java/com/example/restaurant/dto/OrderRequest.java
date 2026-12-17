
package com.example.restaurant.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderRequest(

        @NotNull(message = "Table number is required")
        @Min(value = 1, message = "Table number must be at least 1")
        @Max(value = 50, message = "Table number must not exceed 50")
        Integer tableNumber

) {}
