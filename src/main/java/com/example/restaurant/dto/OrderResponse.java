
package com.example.restaurant.dto;

import com.example.restaurant.entity.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        Integer tableNumber,
        LocalDateTime orderedAt,
        OrderStatus status
) {}
