
package com.example.restaurant.mapper;

import com.example.restaurant.dto.OrderResponse;
import com.example.restaurant.entity.Order;

public class OrderMapper {

    public static OrderResponse toResponse(Order order) {

        return new OrderResponse(
                order.getId(),
                order.getTableNumber(),
                order.getOrderedAt(),
                order.getStatus()
        );
    }
}
