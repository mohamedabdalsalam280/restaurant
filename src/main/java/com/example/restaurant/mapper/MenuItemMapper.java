
package com.example.restaurant.mapper;

import com.example.restaurant.dto.MenuItemResponse;
import com.example.restaurant.entity.MenuItem;

public class MenuItemMapper {

    public static MenuItemResponse toResponse(MenuItem menuItem) {

        return new MenuItemResponse(
                menuItem.getId(),
                menuItem.getName(),
                menuItem.getPrice(),
                menuItem.getAvailable(),
                menuItem.getCategory().getId()
        );
    }
}
