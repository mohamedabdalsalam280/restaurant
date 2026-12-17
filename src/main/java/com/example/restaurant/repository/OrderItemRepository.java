package com.example.restaurant.repository;
import com.example.restaurant.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.restaurant.dto.OrderItemsResponse;
import java.util.ArrayList;
import java.util.List;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {

    boolean existsByMenuItem_Id(Long menuItemId);

    boolean existsByOrder_Id(Long orderId);

    List<OrderItem> findByOrder_Id(Long orderId);

}