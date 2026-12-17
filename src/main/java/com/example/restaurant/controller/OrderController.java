package com.example.restaurant.controller;
import com.example.restaurant.dto.OrderRequest;
import com.example.restaurant.dto.OrderResponse;
import com.example.restaurant.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.restaurant.dto.OrderItemRequest;
import com.example.restaurant.dto.OrderItemResponse;
import com.example.restaurant.dto.OrderItemsResponse;
import com.example.restaurant.dto.OrderStatusRequest;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // GET /api/orders
    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    // GET /api/orders/{id}
    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // POST /api/orders
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request
    ) {
        OrderResponse response = orderService.createOrder(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // PUT /api/orders/{id}
    @PutMapping("/{id}")
    public OrderResponse updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequest request
    ) {
        return orderService.updateOrder(id, request);
    }

    // DELETE /api/orders/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{id}/items")
    public ResponseEntity<OrderItemResponse> addOrderItem(
            @PathVariable Long id,
            @Valid @RequestBody OrderItemRequest request
    ) {
        OrderItemResponse response =
                orderService.addOrderItem(id, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }



    @GetMapping("/{id}/items")
    public OrderItemsResponse getOrderItems(
            @PathVariable Long id
    ) {
        return orderService.getOrderItems(id);
    }



    @PutMapping("/{id}/status")
    public OrderResponse updateOrderStatus(
            @PathVariable Long id,
            @Valid @RequestBody OrderStatusRequest request
    ) {
        return orderService.updateOrderStatus(id, request);
    }

}
