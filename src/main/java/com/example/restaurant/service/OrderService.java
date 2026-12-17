
package com.example.restaurant.service;

import com.example.restaurant.dto.*;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.entity.Order;
import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.entity.OrderItem;
import com.example.restaurant.dto.OrderStatusRequest;
import com.example.restaurant.exception.MenuItemNotFoundException;
import com.example.restaurant.mapper.OrderItemMapper;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.entity.OrderStatus;
import com.example.restaurant.exception.OrderNotFoundException;
import com.example.restaurant.mapper.OrderMapper;
import com.example.restaurant.repository.OrderRepository;
import org.springframework.stereotype.Service;
import com.example.restaurant.repository.OrderItemRepository;
import com.example.restaurant.exception.ConflictException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            MenuItemRepository menuItemRepository
    ) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        return OrderMapper.toResponse(order);
    }

    public OrderResponse createOrder(OrderRequest request) {
        Order order = new Order();

        order.setTableNumber(request.tableNumber());
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.NEW);

        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toResponse(savedOrder);
    }
    public OrderResponse updateOrder(Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        order.setTableNumber(request.tableNumber());

        Order updatedOrder = orderRepository.save(order);

        return OrderMapper.toResponse(updatedOrder);
    }

    public OrderItemResponse addOrderItem(Long orderId, OrderItemRequest request) {

        // 1. Find the order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        // 2. Check order status
        if (order.getStatus() == OrderStatus.SERVED) {
            throw new ConflictException(
                    "Cannot add items to a served order"
            );
        }

        // 3. Find the menu item
        MenuItem menuItem = menuItemRepository.findById(request.menuItemId())
                .orElseThrow(() ->
                        new MenuItemNotFoundException(request.menuItemId())
                );

        // 4. Check item availability
        if (!menuItem.getAvailable()) {
            throw new ConflictException(
                    "Cannot order an unavailable menu item"
            );
        }

        // 5. Create order item
        OrderItem orderItem = new OrderItem();

        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);
        orderItem.setQuantity(request.quantity());

        // 6. Save order item
        OrderItem savedOrderItem = orderItemRepository.save(orderItem);

        return OrderItemMapper.toResponse(savedOrderItem);
    }


    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        if (orderItemRepository.existsByOrder_Id(id)) {
            throw new ConflictException(
                    "Cannot delete order because it contains items"
            );
        }

        orderRepository.delete(order);
    }

    public OrderItemsResponse getOrderItems(Long orderId) {

        // 1. Check if the order exists
        orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        // 2. Get all items belonging to this order
        List<OrderItem> orderItems =
                orderItemRepository.findByOrder_Id(orderId);

        // 3. Convert entities to DTOs
        List<OrderItemResponse> itemResponses = new ArrayList<>();

        long total = 0;

        for (OrderItem orderItem : orderItems) {

            OrderItemResponse itemResponse =
                    OrderItemMapper.toResponse(orderItem);

            itemResponses.add(itemResponse);

            total += itemResponse.subtotal();
        }

        // 4. Return order items and total
        return new OrderItemsResponse(
                orderId,
                itemResponses,
                total
        );
    }

    public OrderResponse updateOrderStatus(
            Long orderId,
            OrderStatusRequest request
    ) {

        // 1. Find the order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        // 2. Get current and requested statuses
        OrderStatus currentStatus = order.getStatus();
        OrderStatus newStatus = request.status();

        // 3. Check forward-only transition
        if (newStatus.ordinal() <= currentStatus.ordinal()) {
            throw new ConflictException(
                    "Order status can only move forward"
            );
        }

        // 4. Update status
        order.setStatus(newStatus);

        // 5. Save and return
        Order updatedOrder = orderRepository.save(order);

        return OrderMapper.toResponse(updatedOrder);
    }


}
