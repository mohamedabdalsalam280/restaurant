
package com.example.restaurant.service;
import com.example.restaurant.repository.OrderItemRepository;
import com.example.restaurant.dto.MenuItemRequest;
import com.example.restaurant.dto.MenuItemResponse;
import com.example.restaurant.entity.Category;
import com.example.restaurant.entity.MenuItem;
import com.example.restaurant.exception.CategoryNotFoundException;
import com.example.restaurant.exception.ConflictException;
import com.example.restaurant.exception.MenuItemNotFoundException;
import com.example.restaurant.mapper.MenuItemMapper;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;
    private final OrderItemRepository orderItemRepository;
    public MenuItemService(
            MenuItemRepository menuItemRepository,
            CategoryRepository categoryRepository,
            OrderItemRepository orderItemRepository) {

        this.menuItemRepository = menuItemRepository;
        this.categoryRepository = categoryRepository;
        this.orderItemRepository = orderItemRepository;
    }

    // Get all menu items
    public List<MenuItemResponse> getAllMenuItems() {

        return menuItemRepository.findAll()
                .stream()
                .map(MenuItemMapper::toResponse)
                .toList();
    }

    // Get menu item by ID
    public MenuItemResponse getMenuItemById(Long id) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));

        return MenuItemMapper.toResponse(menuItem);
    }

    // Create menu item
    public MenuItemResponse createMenuItem(MenuItemRequest request) {

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException(request.categoryId()));

        boolean duplicate = menuItemRepository
                .existsByNameIgnoreCaseAndCategory_Id(
                        request.name(),
                        request.categoryId()
                );

        if (duplicate) {
            throw new ConflictException(
                    "Menu item name already exists in this category"
            );
        }

        MenuItem menuItem = new MenuItem();

        menuItem.setName(request.name());
        menuItem.setPrice(request.price());
        menuItem.setAvailable(request.available());
        menuItem.setCategory(category);

        MenuItem savedMenuItem = menuItemRepository.save(menuItem);

        return MenuItemMapper.toResponse(savedMenuItem);
    }
    public void deleteMenuItem(Long id) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));

        if (orderItemRepository.existsByMenuItem_Id(id)) {
            throw new ConflictException(
                    "Cannot delete menu item because it is used in orders"
            );
        }

        menuItemRepository.delete(menuItem);
    }
    // Update menu item
    public MenuItemResponse updateMenuItem(
            Long id,
            MenuItemRequest request) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException(request.categoryId()));

        boolean duplicate = menuItemRepository
                .existsByNameIgnoreCaseAndCategory_IdAndIdNot(
                        request.name(),
                        request.categoryId(),
                        id
                );

        if (duplicate) {
            throw new ConflictException(
                    "Menu item name already exists in this category"
            );
        }

        menuItem.setName(request.name());
        menuItem.setPrice(request.price());
        menuItem.setAvailable(request.available());
        menuItem.setCategory(category);

        MenuItem updatedMenuItem = menuItemRepository.save(menuItem);

        return MenuItemMapper.toResponse(updatedMenuItem);
    }
}
