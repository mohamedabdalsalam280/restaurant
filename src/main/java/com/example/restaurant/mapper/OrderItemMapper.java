
package com.example.restaurant.mapper;

import com.example.restaurant.dto.OrderItemResponse;
import com.example.restaurant.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItemResponse toResponse(OrderItem orderItem) {

        Long price = orderItem.getMenuItem().getPrice().longValue();

        Long quantity = orderItem.getQuantity().longValue();

        Long subtotal = price * quantity;

        return new OrderItemResponse(
                orderItem.getId(),
                orderItem.getMenuItem().getId(),
                orderItem.getMenuItem().getName(),
                orderItem.getMenuItem().getPrice(),
                orderItem.getQuantity(),
                subtotal
        );
    }
}
