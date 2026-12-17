
package com.example.restaurant.dto;

import java.util.List;

public record OrderItemsResponse(

        Long orderId,
        List<OrderItemResponse> items,
        Long total

) {}
