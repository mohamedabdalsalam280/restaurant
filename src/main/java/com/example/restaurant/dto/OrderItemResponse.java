
package com.example.restaurant.dto;

public record OrderItemResponse(

        Long id,
        Long menuItemId,
        String menuItemName,
        Integer price,
        Integer quantity,
        Long subtotal

) {}
