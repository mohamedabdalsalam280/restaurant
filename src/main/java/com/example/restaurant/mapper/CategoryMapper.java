
package com.example.restaurant.mapper;

import com.example.restaurant.dto.CategoryResponse;
import com.example.restaurant.entity.Category;

public class CategoryMapper {

    public static CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName()
        );
    }
}
