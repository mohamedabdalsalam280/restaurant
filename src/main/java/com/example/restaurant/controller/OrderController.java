
package com.example.restaurant.controller;

import com.example.restaurant.dto.OrderItemRequest;
import com.example.restaurant.dto.OrderItemResponse;
import com.example.restaurant.dto.OrderItemsResponse;
import com.example.restaurant.dto.OrderRequest;
import com.example.restaurant.dto.OrderResponse;
import com.example.restaurant.dto.OrderStatusRequest;
import com.example.restaurant.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(
            @Valid @RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @PutMapping("/{id}")
    public OrderResponse updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequest request) {
        return orderService.updateOrder(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }

    @PostMapping("/{id}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderItemResponse addOrderItem(
            @PathVariable Long id,
            @Valid @RequestBody OrderItemRequest request) {
        return orderService.addOrderItem(id, request);
    }

    @GetMapping("/{id}/items")
    public OrderItemsResponse getOrderItems(
            @PathVariable Long id) {
        return orderService.getOrderItems(id);
    }

    @PutMapping("/{id}/status")
    public OrderResponse updateOrderStatus(
            @PathVariable Long id,
            @Valid @RequestBody OrderStatusRequest request) {
        return orderService.updateOrderStatus(id, request);
    }
}
