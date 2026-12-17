package com.example.restaurant.repository;

import com.example.restaurant.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository
        extends JpaRepository<MenuItem, Long> {

    boolean existsByNameIgnoreCaseAndCategory_Id(
            String name, Long categoryId);

    boolean existsByNameIgnoreCaseAndCategory_IdAndIdNot(
            String name, Long categoryId, Long id);

    boolean existsByCategory_Id(Long categoryId);

    List<MenuItem> findByCategory_Id(Long categoryId);
}